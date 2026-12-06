package com.portfolio.qa.automation.pages;

import org.openqa.selenium.By;

/**
 * Product details page on SauceDemo.
 */
public class ProductDetailsPage extends BasePage {

    private static final By TITLE = By.className("title");
    private static final By PRODUCT_NAME = By.cssSelector("[data-test='inventory-item-name']");
    private static final By PRODUCT_PRICE = By.cssSelector("[data-test='inventory-item-price']");
    private static final By ADD_TO_CART = By.id("add-to-cart-button");
    private static final By BACK_TO_PRODUCTS = By.id("back-to-products");

    public boolean isLoaded() {
        return isDisplayed(TITLE) && isDisplayed(PRODUCT_NAME);
    }

    public String pageTitle() {
        return textOf(TITLE);
    }

    public String productName() {
        return textOf(PRODUCT_NAME);
    }

    public String productPrice() {
        return textOf(PRODUCT_PRICE);
    }

    public ProductDetailsPage addToCart() {
        if (isDisplayed(ADD_TO_CART)) {
            click(ADD_TO_CART);
        }
        return this;
    }

    public boolean isAddToCartVisible() {
        return isDisplayed(ADD_TO_CART);
    }

    public InventoryPage clickBackToProducts() {
        click(BACK_TO_PRODUCTS);
        return new InventoryPage();
    }
}