package com.portfolio.qa.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * SauceDemo inventory (products) page. Every product is rendered as a
 * {@code div.inventory_item} whose {@code data-test} attribute carries the product
 * identifier, which makes name-based locators deterministic.
 */
public final class InventoryPage extends BasePage {

    private static final By TITLE = By.className("title");
    private static final By INVENTORY_LIST = By.className("inventory_list");
    private static final By INVENTORY_ITEMS = By.cssSelector(".inventory_item");
    private static final By ITEM_NAMES = By.cssSelector("[data-test='inventory-item-name']");
    private static final By ITEM_PRICES = By.cssSelector("[data-test='inventory-item-price']");
    private static final By SORT_DROPDOWN = By.cssSelector("[data-test='product-sort-container']");
    private static final By CART_BADGE = By.cssSelector("[data-test='shopping-cart-badge']");
    private static final By CART_LINK = By.cssSelector("[data-test='shopping-cart-link']");

    /** Sort values match the option values in the product-sort-container select. */
    public static final String SORT_NAME_AZ = "az";
    public static final String SORT_NAME_ZA = "za";
    public static final String SORT_PRICE_LOW_HIGH = "lohi";
    public static final String SORT_PRICE_HIGH_LOW = "hilo";

    public InventoryPage() {
        super();
    }

    public boolean isLoaded() {
        return isDisplayed(INVENTORY_LIST) && "Products".equals(pageTitle());
    }

    public int itemCount() {
        return allPresent(INVENTORY_ITEMS).size();
    }

    public List<String> productNames() {
        return textsOf(ITEM_NAMES);
    }

    public List<Double> productPrices() {
        List<Double> prices = new ArrayList<>();
        for (String priceText : textsOf(ITEM_PRICES)) {
            prices.add(priceAsDouble(priceText));
        }
        return Collections.unmodifiableList(prices);
    }

    public InventoryPage sortBy(String sortValue) {
        selectByValue(SORT_DROPDOWN, sortValue);
        // The sort re-renders the list; wait for the first item to be visible again.
        visible(INVENTORY_ITEMS);
        return this;
    }

    public String selectedSortValue() {
        return attributeOf(SORT_DROPDOWN, "value");
    }

    /** Adds the named product to the cart using its stable data-test locator. */
    public InventoryPage addToCart(String productName) {
        String id = slug(productName);
        By addButton = By.cssSelector("[data-test='add-to-cart-" + id + "']");
        scrollIntoView(addButton);
        click(addButton);
        return this;
    }

    public InventoryPage removeFromCart(String productName) {
        String id = slug(productName);
        By removeButton = By.cssSelector("[data-test='remove-" + id + "']");
        scrollIntoView(removeButton);
        click(removeButton);
        return this;
    }

    public boolean isAddToCartButtonVisible(String productName) {
        return isDisplayed(By.cssSelector("[data-test='add-to-cart-" + slug(productName) + "']"));
    }

    public boolean isRemoveButtonVisible(String productName) {
        return isDisplayed(By.cssSelector("[data-test='remove-" + slug(productName) + "']"));
    }

    public int cartBadgeCount() {
        if (!isDisplayed(CART_BADGE)) {
            return 0;
        }
        String badgeText = textOf(CART_BADGE).trim();
        return badgeText.isEmpty() ? 0 : Integer.parseInt(badgeText);
    }

    public CartPage openCart() {
        click(CART_LINK);
        return new CartPage();
    }

    /** Alias for openCart() for more fluent test code. */
    public CartPage clickCartIcon() {
        click(CART_BADGE);
        return new CartPage();
    }

    /** Convenience method to add item by exact product name. */
    public InventoryPage addToCartByName(String productName) {
        addToCart(productName);
        return this;
    }

    public InventoryPage sortByPriceLowToHigh() {
        sortBy(SORT_PRICE_LOW_HIGH);
        return this;
    }

    public InventoryPage sortByPriceHighToLow() {
        sortBy(SORT_PRICE_HIGH_LOW);
        return this;
    }

    public MenuComponent openMenu() {
        return new MenuComponent();
    }

    public ProductDetailsPage openProductDetails(String productName) {
        By link = By.xpath("//div[@class='inventory_item_name' or @data-test='inventory-item-name']"
                + "[normalize-space()='" + productName + "']");
        click(link);
        return new ProductDetailsPage();
    }

    /** True when the current names list is sorted alphabetically ascending. */
    public boolean areNamesSortedAZ() {
        List<String> names = productNames();
        List<String> sorted = new ArrayList<>(names);
        Collections.sort(sorted);
        return names.equals(sorted);
    }

    public boolean areNamesSortedZA() {
        List<String> names = productNames();
        List<String> sorted = new ArrayList<>(names);
        sorted.sort(Comparator.reverseOrder());
        return names.equals(sorted);
    }

    public boolean arePricesSortedLowToHigh() {
        return isSortedAscending(productPrices());
    }

    public boolean arePricesSortedHighToLow() {
        return isSortedDescending(productPrices());
    }

    private boolean isSortedAscending(List<Double> values) {
        for (int i = 1; i < values.size(); i++) {
            if (values.get(i) < values.get(i - 1)) {
                return false;
            }
        }
        return true;
    }

    private boolean isSortedDescending(List<Double> values) {
        for (int i = 1; i < values.size(); i++) {
            if (values.get(i) > values.get(i - 1)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Converts a product name into the slug SauceDemo uses in its data-test attributes.
     * Example: "Sauce Labs Backpack" -> "sauce-labs-backpack".
     */
    public static String slug(String productName) {
        return productName.trim()
                .toLowerCase()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "");
    }

    // Kept package-private on purpose so the class stays focused on inventory concerns.
    WebElement firstItem() {
        return visible(INVENTORY_ITEMS);
    }
}