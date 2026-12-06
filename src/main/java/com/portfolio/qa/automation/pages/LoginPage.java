package com.portfolio.qa.automation.pages;

import org.openqa.selenium.By;

/**
 * SauceDemo login page. Locators use {@code id} and {@code data-test} attributes,
 * which are the most stable options available on the page.
 */
public final class LoginPage extends BasePage {

    private static final By USERNAME = By.id("user-name");
    private static final By PASSWORD = By.name("password");
    private static final By LOGIN_BUTTON = By.id("login-button");
    private static final By ERROR_HEADING = By.cssSelector("h3[data-test='error']");
    private static final By ERROR_CONTAINER = By.cssSelector("[data-test='error']");
    private static final By LOGO = By.className("login_logo");

    public LoginPage() {
        super();
    }

    public LoginPage open() {
        openUrl(configBaseUrl());
        return this;
    }

    public LoginPage enterUsername(String username) {
        type(USERNAME, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(PASSWORD, password);
        return this;
    }

    public LoginPage clearUsername() {
        clear(USERNAME);
        return this;
    }

    public LoginPage clearPassword() {
        clear(PASSWORD);
        return this;
    }

    public LoginPage clickLogin() {
        click(LOGIN_BUTTON);
        return this;
    }

    /**
     * Fills credentials and submits. Does not assert the outcome—the caller verifies
     * either the inventory page or the login error banner.
     */
    public LoginPage loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return this;
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(ERROR_CONTAINER);
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(ERROR_CONTAINER);
    }

    /** Logs in and returns InventoryPage. Use when login is expected to succeed. */
    public InventoryPage loginAsSuccess(String username, String password) {
        loginAs(username, password);
        return new InventoryPage();
    }

    public String errorMessage() {
        return textOf(ERROR_HEADING);
    }

    public boolean isLoginFormDisplayed() {
        return isDisplayed(USERNAME) && isDisplayed(PASSWORD) && isDisplayed(LOGIN_BUTTON);
    }

    public boolean isLogoDisplayed() {
        return isDisplayed(LOGO);
    }

    public String getUsernameValue() {
        return attributeOf(USERNAME, "value");
    }

    private String configBaseUrl() {
        return getBaseUrl();
    }
}