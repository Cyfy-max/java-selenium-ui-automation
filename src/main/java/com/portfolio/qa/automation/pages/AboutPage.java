package com.portfolio.qa.automation.pages;

import org.openqa.selenium.By;

/**
 * About page on SauceDemo.
 */
public class AboutPage extends BasePage {

    private static final By CONTENT = By.cssSelector(".login_page_wrap");

    public boolean isLoaded() {
        return isDisplayed(CONTENT);
    }
}