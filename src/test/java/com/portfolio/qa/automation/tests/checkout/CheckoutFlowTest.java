package com.portfolio.qa.automation.tests.checkout;

import com.portfolio.qa.automation.base.BaseTest;
import com.portfolio.qa.automation.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutFlowTest extends BaseTest {

    @Test(description = "Complete an end-to-end checkout flow")
    public void checkout_shouldSucceed() {
        LoginPage loginPage = new LoginPage();
        InventoryPage inventoryPage = loginPage.loginAsSuccess("standard_user", "secret_sauce");

        inventoryPage.addToCartByName("Sauce Labs Backpack");
        CartPage cartPage = inventoryPage.clickCartIcon();
        Assert.assertTrue(cartPage.isLoaded(), "Cart page should be loaded");

        CheckoutInfoPage infoPage = cartPage.checkout();
        infoPage.enterFirstName("John");
        infoPage.enterLastName("Doe");
        infoPage.enterZipCode("12345");
        CheckoutReviewPage reviewPage = infoPage.continueToReview();
        Assert.assertTrue(reviewPage.isLoaded(), "Checkout review page should be loaded");

        CheckoutCompletePage completePage = reviewPage.finishOrder();
        Assert.assertTrue(completePage.isPageLoaded(), "Complete page should be loaded");
        Assert.assertEquals(completePage.getConfirmationMessage(), "Thank you for your order!");
    }
}
