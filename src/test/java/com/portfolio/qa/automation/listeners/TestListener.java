package com.portfolio.qa.automation.listeners;

import com.portfolio.qa.automation.driver.DriverManager;
import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.*;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * TestNG listener for Allure reporting integration.
 * Captures screenshots on failure and logs test status.
 */
public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        // Test started
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        Allure.step("Test passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        captureScreenshot(result.getName());
        Allure.step("Test failed: " + result.getName(), io.qameta.allureSeverityLevel.CRITICAL);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        Allure.step("Test skipped: " + result.getName());
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Test failed but within success percentage
    }

    @Override
    public void onStart(ITestContext context) {
        // Suite started
    }

    @Override
    public void onFinish(ITestContext context) {
        // Suite finished
    }

    private void captureScreenshot(String testName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();
            File source = ts.getScreenshotAs(OutputType.FILE);

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
            String timestamp = sdf.format(new Date());
            String fileName = testName + "_" + timestamp + ".png";

            File destination = new File("target/screenshots/" + fileName);
            FileUtils.forceMkdirParent(destination);
            FileUtils.copyFile(source, destination);

            Allure.addAttachment(testName + " Screenshot", "image/png",
                    FileUtils.openInputStream(destination), ".png");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}