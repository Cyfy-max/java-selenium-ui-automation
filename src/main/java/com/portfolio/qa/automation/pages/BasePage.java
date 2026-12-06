package com.portfolio.qa.automation.pages;

import com.portfolio.qa.automation.config.ConfigReader;
import com.portfolio.qa.automation.driver.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;
import java.util.function.Function;

/**
 * Reusable Selenium interaction helpers for all Page Objects.
 *
 * <p>All waits are explicit—no Thread.sleep anywhere in the framework. Page objects
 * delegate every element interaction here so waiting and retry logic stays in one place.</p>
 *
 * <p>Assertions are intentionally excluded; page objects expose state and actions only,
 * and test classes own the verification logic.</p>
 */
public abstract class BasePage {

    protected static final Logger LOG = LoggerFactory.getLogger(BasePage.class);

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final int explicitTimeoutSeconds;

    protected BasePage() {
        this.driver = DriverManager.getDriver();
        ConfigReader config = ConfigReader.getInstance();
        this.explicitTimeoutSeconds = config.getExplicitTimeout();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitTimeoutSeconds));
        this.wait.ignoring(StaleElementReferenceException.class);
    }

    protected WebDriver getDriver() {
        return driver;
    }

    protected String getBaseUrl() {
        return ConfigReader.getInstance().getBaseUrl();
    }

    protected int explicitTimeoutSeconds() {
        return explicitTimeoutSeconds;
    }

    protected WebDriverWait getWait() {
        return wait;
    }

    // ---------------------------------------------------------------- navigations

    protected void openUrl(String url) {
        driver.get(url);
    }

    protected String currentUrl() {
        return driver.getCurrentUrl();
    }

    protected String currentTitle() {
        return driver.getTitle();
    }

    protected void refresh() {
        driver.navigate().refresh();
    }

    // ------------------------------------------------------------------ waits

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement visible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected WebElement clickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected WebElement present(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    protected List<WebElement> allPresent(By locator) {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

    protected List<WebElement> allVisible(By locator) {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
        return driver.findElements(locator);
    }

    protected boolean invisible(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    protected void waitForUrlContains(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }

    protected void waitForTitleContains(String fragment) {
        wait.until(ExpectedConditions.titleContains(fragment));
    }

    protected void waitForElementCount(By locator, int expectedCount) {
        wait.until(ExpectedConditions.numberOfElementsToBe(locator, expectedCount));
    }

    /** Custom expected condition helper for cases Selenium's own conditions do not cover. */
    protected <T> ExpectedCondition<T> customCondition(Function<WebDriver, T> condition) {
        return condition::apply;
    }

    protected <T> T waitUntil(Function<WebDriver, T> condition) {
        return wait.until(condition);
    }

    // ----------------------------------------------------------------- actions

    protected void click(By locator) {
        clickable(locator).click();
    }

    protected void click(WebElement element) {
        clickable(element).click();
    }

    protected void safeClick(By locator) {
        int attempts = 0;
        while (attempts < 3) {
            try {
                clickable(locator).click();
                return;
            } catch (StaleElementReferenceException e) {
                attempts++;
                LOG.debug("Stale element for {}, retrying attempt {}", locator, attempts);
            }
        }
        throw new TimeoutException("Could not click element " + locator + " after " + attempts + " retries");
    }

    protected void type(By locator, String value) {
        WebElement element = visible(locator);
        element.clear();
        element.sendKeys(value);
    }

    protected void typeRaw(By locator, String value) {
        visible(locator).sendKeys(value);
    }

    protected void clear(By locator) {
        visible(locator).clear();
    }

    protected void submit(By locator) {
        visible(locator).submit();
    }

    protected void selectByValue(By locator, String value) {
        new org.openqa.selenium.support.ui.Select(visible(locator)).selectByValue(value);
    }

    protected void selectByVisibleText(By locator, String text) {
        new org.openqa.selenium.support.ui.Select(visible(locator)).selectByVisibleText(text);
    }

    // ------------------------------------------------------------------- reads

    protected String textOf(By locator) {
        return visible(locator).getText();
    }

    protected String textOf(WebElement element) {
        return visible(element).getText();
    }

    protected String attributeOf(By locator, String name) {
        return visible(locator).getAttribute(name);
    }

    protected String attributeOf(WebElement element, String name) {
        return visible(element).getAttribute(name);
    }

    protected List<String> textsOf(By locator) {
        List<String> values = new java.util.ArrayList<>();
        for (WebElement element : allVisible(locator)) {
            values.add(element.getText());
        }
        return java.util.Collections.unmodifiableList(values);
    }

    protected List<String> attributesOf(By locator, String name) {
        List<String> values = new java.util.ArrayList<>();
        for (WebElement element : allVisible(locator)) {
            values.add(element.getAttribute(name));
        }
        return java.util.Collections.unmodifiableList(values);
    }

    public String pageTitle() {
        return driver.getTitle();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return driver.findElements(locator).stream().anyMatch(WebElement::isDisplayed);
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (StaleElementReferenceException e) {
            return false;
        }
    }

    protected boolean isEnabled(By locator) {
        try {
            return driver.findElement(locator).isEnabled();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    protected boolean isSelected(By locator) {
        try {
            return driver.findElement(locator).isSelected();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    protected double priceAsDouble(String priceText) {
        String cleaned = priceText.replaceAll("[^0-9.]", "");
        if (cleaned.isEmpty()) {
            throw new NumberFormatException("No numeric value found in price text: '" + priceText + "'");
        }
        return Double.parseDouble(cleaned);
    }

    // ------------------------------------------------------------------- helpers

    protected void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({behavior:'smooth',block:'center'});", element);
    }

    protected void scrollIntoView(By locator) {
        scrollIntoView(visible(locator));
    }

    protected String pageSource() {
        return driver.getPageSource();
    }

    /** Last resort; explicit waits are the correct answer for any flaky interaction. */
    @Deprecated
    protected void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Thread was interrupted while paused", e);
        }
    }
}