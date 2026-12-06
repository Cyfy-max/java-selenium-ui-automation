package com.portfolio.qa.automation.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Properties;

/**
 * Centralized configuration reader with environment switching and runtime overrides.
 *
 * <p>Resolution order for every key:</p>
 * <ol>
 *   <li>JVM system property ({@code -Dkey=value})</li>
 *   <li>{@code config/{env}.properties} (qa, staging, dev)</li>
 *   <li>{@code config/config.properties} (shared defaults)</li>
 * </ol>
 */
public final class ConfigReader {

    private static final Logger LOG = LoggerFactory.getLogger(ConfigReader.class);

    private static final String DEFAULT_ENV = "qa";
    private static final String SHARED_CONFIG = "config/config.properties";

    private static volatile ConfigReader instance;

    private final Properties properties = new Properties();
    private final String environment;

    private ConfigReader() {
        this.environment = resolveEnvironment();
        loadDefaults();
        loadEnvironmentOverrides();
    }

    public static ConfigReader getInstance() {
        ConfigReader local = instance;
        if (local == null) {
            synchronized (ConfigReader.class) {
                local = instance;
                if (local == null) {
                    local = new ConfigReader();
                    instance = local;
                }
            }
        }
        return local;
    }

    /** Test hook: clears the singleton so a different -Denv can be picked up. */
    public static synchronized void reset() {
        instance = null;
    }

    private String resolveEnvironment() {
        String env = System.getProperty("env", DEFAULT_ENV).trim().toLowerCase();
        if (env.isEmpty()) {
            return DEFAULT_ENV;
        }
        return env;
    }

    private void loadDefaults() {
        loadResource(SHARED_CONFIG, true);
    }

    private void loadEnvironmentOverrides() {
        loadResource("config/" + environment + ".properties", false);
    }

    private void loadResource(String path, boolean required) {
        try (InputStream stream = Thread.currentThread().getContextClassLoader().getResourceAsStream(path)) {
            if (stream == null) {
                if (required) {
                    throw new IllegalStateException("Required configuration resource missing on classpath: " + path);
                }
                LOG.info("No environment-specific config for env '{}' ({} not found), using shared defaults",
                        environment, path);
                return;
            }
            properties.load(stream);
            LOG.info("Loaded configuration from {}", path);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to load configuration resource: " + path, e);
        }
    }

    private String raw(String key) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue.trim();
        }
        String fileValue = properties.getProperty(key);
        return fileValue == null ? null : fileValue.trim();
    }

    public String get(String key) {
        return raw(key);
    }

    public String get(String key, String defaultValue) {
        String value = raw(key);
        return value == null || value.isEmpty() ? defaultValue : value;
    }

    public int getInt(String key, int defaultValue) {
        String value = raw(key);
        if (value == null || value.isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            LOG.warn("Invalid integer for '{}': '{}'. Falling back to {}", key, value, defaultValue);
            return defaultValue;
        }
    }

    public boolean getBoolean(String key, boolean defaultValue) {
        String value = raw(key);
        if (value == null || value.isEmpty()) {
            return defaultValue;
        }
        return Boolean.parseBoolean(value);
    }

    public String getEnvironment() {
        return environment;
    }

    /**
     * Base URL resolution: -DbaseUrl wins, then base.url.{env}, then base.url.
     */
    public String getBaseUrl() {
        String override = raw("baseUrl");
        if (override != null && !override.isEmpty()) {
            return stripTrailingSlash(override);
        }
        String envSpecific = raw("base.url." + environment);
        if (envSpecific != null && !envSpecific.isEmpty()) {
            return stripTrailingSlash(envSpecific);
        }
        return stripTrailingSlash(get("base.url", "https://www.saucedemo.com"));
    }

    private String stripTrailingSlash(String url) {
        return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
    }

    public BrowserType getBrowser() {
        return BrowserType.from(get("browser", "chrome"));
    }

    public boolean isHeadless() {
        return getBoolean("headless", false);
    }

    public int getExplicitTimeout() {
        return getInt("timeout.explicit", 10);
    }

    public int getPageLoadTimeout() {
        return getInt("timeout.page.load", 30);
    }

    public int getImplicitTimeout() {
        return getInt("timeout.implicit", 0);
    }

    /** Public demo credentials for SauceDemo. Never put real secrets here. */
    public String getValidUsername() {
        return get("credentials.valid.username", "standard_user");
    }

    public String getValidPassword() {
        return get("credentials.valid.password", "secret_sauce");
    }

    public String getLockedOutUsername() {
        return get("credentials.locked.username", "locked_out_user");
    }
}
