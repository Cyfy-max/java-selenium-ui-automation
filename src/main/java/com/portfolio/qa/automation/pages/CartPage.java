package com.portfolio.qa.automation.pages;

import org.openqa.selenium.By;

import java.util.List;

/**
 * SauceDemo shopping cart page.
 */
public final class CartPage extends BasePage {

    private static final By TITLE = By.className("title");
    private static final By CART_LIST = By.className("cart_list");
    private static final By CART_ITEMS = By.cssSelector(".cart_item");
    private static final By ITEM_NAMES = By.cssSelector("[data-test='inventory-item-name']");
    private static final By CONTINUE_SHOPPING = By.id("continue-shopping");
    private static final By CHECKOUT = By.id("checkout");

    public CartPage() {
        super();
    }

    public boolean isLoaded() {
        return isDisplayed(CART_LIST) && "Your Cart".equals(pageTitle());
    }

    public int itemCount() {
        return allPresent(CART_ITEMS).size();
    }

    public List<String> itemNames() {
        return textsOf(ITEM_NAMES);
    }

    public boolean containsItem(String productName) {
        return itemNames().contains(productName);
    }

    public CartPage removeItem(String productName) {
        By remove = By.cssSelector("[data-test='remove-" + InventoryPage.slug(productName) + "']");
        click(remove);
        return this;
    }

    public InventoryPage continueShopping() {
        click(CONTINUE_SHOPPING);
        return new InventoryPage();
    }

    public CheckoutInfoPage checkout() {
        click(CHECKOUT);
        return new CheckoutInfoPage();
    }
}