package com.portfolio.qa.automation.base;

import com.portfolio.qa.automation.driver.DriverManager;
import com.portfolio.qa.automation.listeners.TestListener;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

@Listeners(TestListener.class)
public class BaseTest {

    @BeforeMethod
    public void setup() {
        DriverManager.initDriver();
        DriverManager.getDriver().get("https://www.saucedemo.com");
    }

    @AfterMethod
    public void teardown() {
        DriverManager.quitDriver();
    }
}
