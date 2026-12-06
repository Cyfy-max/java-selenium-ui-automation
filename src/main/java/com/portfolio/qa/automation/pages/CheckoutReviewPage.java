package com.portfolio.qa.automation.pages;

import org.openqa.selenium.By;

/**
 * SauceDemo checkout review page.
 */
public final class CheckoutReviewPage extends BasePage {

    private static final By TITLE = By.className("title");
    private static final By TOTAL_LABEL = By.cssSelector("[data-test='total-label']");
    private static final By TOTAL_VALUE = By.cssSelector("[data-test='total-price']");
    private static final By FINISH = By.id("finish");

    public CheckoutReviewPage() {
        super();
    }

    public boolean isLoaded() {
        return isDisplayed(TITLE) && isDisplayed(FINISH);
    }

    public String totalAmount() {
        if (isDisplayed(TOTAL_VALUE)) {
            return textOf(TOTAL_VALUE);
        }
        return "$0.00";
    }

    public String totalLabel() {
        return textOf(TOTAL_LABEL);
    }

    public CheckoutCompletePage finishOrder() {
        click(FINISH);
        return new CheckoutCompletePage();
    }
}