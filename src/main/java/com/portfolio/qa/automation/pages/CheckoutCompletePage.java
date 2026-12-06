package com.portfolio.qa.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

/**
 * Checkout Complete page object for SauceDemo.
 */
public class CheckoutCompletePage extends BasePage {

    private static final By COMPLETE_HEADER = By.className("complete-header");
    private static final By BACK_TO_PRODUCTS = By.id("back-to-products");

    public CheckoutCompletePage() {
        PageFactory.initElements(getDriver(), this);
    }

    public boolean isPageLoaded() {
        return isDisplayed(COMPLETE_HEADER);
    }

    public String getConfirmationMessage() {
        return textOf(COMPLETE_HEADER);
    }

    public InventoryPage clickBackToProducts() {
        click(BACK_TO_PRODUCTS);
        return new InventoryPage();
    }
}
