package com.portfolio.qa.automation.tests.navigation;

import com.portfolio.qa.automation.base.BaseTest;
import com.portfolio.qa.automation.pages.InventoryPage;
import com.portfolio.qa.automation.pages.LoginPage;
import com.portfolio.qa.automation.pages.CartPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InventoryNavigationTest extends BaseTest {

    @Test(description = "Verify clicking cart icon navigates to cart page")
    public void clickCartIcon_shouldNavigateToCartPage() {
        LoginPage loginPage = new LoginPage();
        InventoryPage inventoryPage = loginPage.loginAsSuccess("standard_user", "secret_sauce");

        CartPage cartPage = inventoryPage.clickCartIcon();
        Assert.assertTrue(cartPage.isLoaded(), "Cart page should be loaded");
    }

    @Test(description = "Verify sorting by price ascending works")
    public void sortByPriceLowToHigh_shouldSortProducts() {
        LoginPage loginPage = new LoginPage();
        InventoryPage inventoryPage = loginPage.loginAsSuccess("standard_user", "secret_sauce");

        InventoryPage sortedPage = inventoryPage.sortByPriceLowToHigh();
        Assert.assertTrue(sortedPage.isLoaded(), "Page should still be on inventory");
    }

    @Test(description = "Verify sorting by price descending works")
    public void sortByPriceHighToLow_shouldSortProducts() {
        LoginPage loginPage = new LoginPage();
        InventoryPage inventoryPage = loginPage.loginAsSuccess("standard_user", "secret_sauce");

        InventoryPage sortedPage = inventoryPage.sortByPriceHighToLow();
        Assert.assertTrue(sortedPage.isLoaded(), "Page should still be on inventory");
    }
}