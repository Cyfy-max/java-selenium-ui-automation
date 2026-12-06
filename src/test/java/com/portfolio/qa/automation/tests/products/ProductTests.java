package com.portfolio.qa.automation.tests.products;

import com.portfolio.qa.automation.base.BaseTest;
import com.portfolio.qa.automation.pages.InventoryPage;
import com.portfolio.qa.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class ProductTests extends BaseTest {

    @Test(description = "Verify all products are displayed on inventory page")
    public void allProducts_shouldBeDisplayed() {
        LoginPage loginPage = new LoginPage();
        InventoryPage inventoryPage = loginPage.loginAsSuccess("standard_user", "secret_sauce");

        Assert.assertTrue(inventoryPage.isLoaded(), "Inventory page should be loaded");
        Assert.assertTrue(inventoryPage.itemCount() >= 6, "Should have at least 6 products");
    }

    @Test(description = "Verify product names are displayed correctly")
    public void productNames_shouldBeVisible() {
        LoginPage loginPage = new LoginPage();
        InventoryPage inventoryPage = loginPage.loginAsSuccess("standard_user", "secret_sauce");

        List<String> names = inventoryPage.productNames();
        Assert.assertFalse(names.isEmpty(), "Product names should not be empty");
    }
}