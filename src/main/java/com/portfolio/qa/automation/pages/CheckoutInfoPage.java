package com.portfolio.qa.automation.pages;

import org.openqa.selenium.By;

/**
 * SauceDemo checkout info page.
 */
public final class CheckoutInfoPage extends BasePage {

    private static final By TITLE = By.className("title");
    private static final By FIRST_NAME = By.id("first-name");
    private static final By LAST_NAME = By.id("last-name");
    private static final By ZIP_CODE = By.id("postal-code");
    private static final By CONTINUE = By.id("continue");
    private static final By CANCEL = By.id("cancel");
    private static final By ERROR = By.cssSelector("[data-test='error']");

    public CheckoutInfoPage() {
        super();
    }

    public boolean isLoaded() {
        return isDisplayed(FIRST_NAME) && isDisplayed(LAST_NAME) && isDisplayed(ZIP_CODE);
    }

    public CheckoutInfoPage enterFirstName(String firstName) {
        type(FIRST_NAME, firstName);
        return this;
    }

    public CheckoutInfoPage enterLastName(String lastName) {
        type(LAST_NAME, lastName);
        return this;
    }

    public CheckoutInfoPage enterZipCode(String zipCode) {
        type(ZIP_CODE, zipCode);
        return this;
    }

    public CheckoutInfoPage enterDetails(String firstName, String lastName, String zipCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterZipCode(zipCode);
        return this;
    }

    public CheckoutInfoPage clearFirstName() {
        clear(FIRST_NAME);
        return this;
    }

    public CheckoutInfoPage clearLastName() {
        clear(LAST_NAME);
        return this;
    }

    public CheckoutInfoPage clearZipCode() {
        clear(ZIP_CODE);
        return this;
    }

    public CheckoutInfoPage clearAll() {
        return clearFirstName().clearLastName().clearZipCode();
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(ERROR);
    }

    public String errorMessage() {
        return textOf(By.cssSelector("h3[data-test='error']"));
    }

    public CheckoutReviewPage continueToReview() {
        click(CONTINUE);
        return new CheckoutReviewPage();
    }
}