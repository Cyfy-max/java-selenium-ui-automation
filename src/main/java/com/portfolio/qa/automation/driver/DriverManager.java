package com.portfolio.qa.automation.driver;

import com.portfolio.qa.automation.config.BrowserType;
import com.portfolio.qa.automation.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * Thread-safe singleton factory for WebDriver instances.
 *
 * <p>Uses ThreadLocal to ensure each parallel test thread receives its own
 * isolated WebDriver instance, preventing cross-test contamination.</p>
 *
 * <p>Selenium 4's built-in Selenium Manager downloads the correct driver binary
 * automatically—no external WebDriverManager dependency required.</p>
 */
public final class DriverManager {

    private static final Logger LOG = LoggerFactory.getLogger(DriverManager.class);

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
        // Utility class - prevent instantiation
    }

    /**
     * Creates and stores a new WebDriver for the current thread.
     */
    public static void initDriver() {
        ConfigReader cfg = ConfigReader.getInstance();
        BrowserType browser = cfg.getBrowser();
        boolean headless = cfg.isHeadless();

        LOG.info("Starting {} browser (headless={})", browser, headless);

        WebDriver driver = switch (browser) {
            case CHROME -> createChrome(headless);
            case FIREFOX -> createFirefox(headless);
            case EDGE -> createEdge(headless);
        };

        driver.manage().window().setSize(new org.openqa.selenium.Dimension(1920, 1080));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(cfg.getImplicitTimeout()));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(cfg.getPageLoadTimeout()));
        driver.manage().deleteAllCookies();

        DRIVER.set(driver);
        LOG.debug("WebDriver ready for thread {}", Thread.currentThread().getName());
    }

    private static ChromeDriver createChrome(boolean headless) {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(org.openqa.selenium.PageLoadStrategy.NORMAL);
        addCommonOptions(options, headless);
        return new ChromeDriver(options);
    }

    private static FirefoxDriver createFirefox(boolean headless) {
        FirefoxOptions options = new FirefoxOptions();
        addCommonOptions(options, headless);
        return new FirefoxDriver(options);
    }

    private static EdgeDriver createEdge(boolean headless) {
        EdgeOptions options = new EdgeOptions();
        addCommonOptions(options, headless);
        return new EdgeDriver(options);
    }

    private static void addCommonOptions(ChromeOptions options, boolean headless) {
        if (headless) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1920,1080");
        options.setAcceptInsecureCerts(true);
        options.addArguments("--disable-gpu", "--no-sandbox", "--disable-dev-shm-usage");
    }

    private static void addCommonOptions(FirefoxOptions options, boolean headless) {
        if (headless) {
            options.addArguments("-headless");
        }
        options.setAcceptInsecureCerts(true);
    }

    private static void addCommonOptions(EdgeOptions options, boolean headless) {
        if (headless) {
            options.addArguments("--headless=new");
        }
        options.setAcceptInsecureCerts(true);
        options.addArguments("--disable-gpu", "--no-sandbox");
    }

    /** Returns the driver for the current thread; throws if not initialized. */
    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException(
                "WebDriver not initialized for this thread. Ensure BaseTest.setUp() runs first.");
        }
        return driver;
    }

    /** Quits the driver and removes it from ThreadLocal. Should be called in @AfterMethod. */
    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
                LOG.debug("WebDriver quit for thread {}", Thread.currentThread().getName());
            } catch (Exception e) {
                LOG.warn("Error during driver quit: {}", e.getMessage());
            } finally {
                DRIVER.remove();
            }
        }
    }

    public static boolean isInitialized() {
        return DRIVER.get() != null;
    }
}