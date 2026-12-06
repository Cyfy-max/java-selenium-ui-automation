package com.portfolio.qa.automation.tests.auth;

import com.portfolio.qa.automation.base.BaseTest;
import com.portfolio.qa.automation.pages.InventoryPage;
import com.portfolio.qa.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "Verify successful login with valid credentials")
    public void validLogin_shouldNavigateToInventory() {
        LoginPage loginPage = new LoginPage();
        InventoryPage inventoryPage = loginPage.loginAsSuccess("standard_user", "secret_sauce");

        Assert.assertTrue(inventoryPage.isLoaded(), "Inventory page should be loaded after login");
    }

    @Test(description = "Verify error message with invalid credentials")
    public void invalidLogin_shouldShowError() {
        LoginPage loginPage = new LoginPage();
        loginPage.loginAs("invalid_user", "invalid_password");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match any user"),
                "Error message text should be correct");
    }
}
