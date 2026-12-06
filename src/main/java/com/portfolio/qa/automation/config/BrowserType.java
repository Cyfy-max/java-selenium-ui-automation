package com.portfolio.qa.automation.config;

/**
 * Supported browsers. Driver binaries are resolved by Selenium Manager (Selenium 4),
 * so no WebDriverManager dependency or manual driver path is required.
 */
public enum BrowserType {
    CHROME,
    FIREFOX,
    EDGE;

    public static BrowserType from(String value) {
        if (value == null || value.isBlank()) {
            return CHROME;
        }
        return switch (value.trim().toLowerCase()) {
            case "chrome", "chromium", "googlechrome" -> CHROME;
            case "firefox", "ff" -> FIREFOX;
            case "edge", "msedge", "microsoftedge" -> EDGE;
            default -> throw new IllegalArgumentException(
                    "Unsupported browser '" + value + "'. Supported values: chrome, firefox, edge");
        };
    }
}
