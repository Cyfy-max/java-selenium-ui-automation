package com.portfolio.qa.automation.testdata;

import org.testng.annotations.DataProvider;

/**
 * TestNG data providers for data-driven testing.
 */
public class TestDataProviders {

    @DataProvider(name = "loginCredentials")
    public Object[][] loginCredentials() {
        return new Object[][]{
            {"standard_user", "secret_sauce", true},
            {"locked_out_user", "secret_sauce", false},
            {"problem_user", "secret_sauce", true},
            {"performance_glitch_user", "secret_sauce", true}
        };
    }

    @DataProvider(name = "validCredentials")
    public Object[][] validCredentials() {
        return new Object[][]{
            {"standard_user", "secret_sauce"},
            {"problem_user", "secret_sauce"},
            {"performance_glitch_user", "secret_sauce"}
        };
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentials() {
        return new Object[][]{
            {"invalid_user", "invalid_password"},
            {"standard_user", "wrong_password"},
            {"wrong_user", "secret_sauce"}
        };
    }

    @DataProvider(name = "checkoutData")
    public Object[][] checkoutData() {
        return new Object[][]{
            {"John", "Doe", "12345"},
            {"Jane", "Smith", "67890"},
            {"Test", "User", "11111"}
        };
    }
}