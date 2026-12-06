package com.portfolio.qa.automation.pages;

import org.openqa.selenium.By;

/**
 * Sidebar menu component with navigation links.
 */
public class MenuComponent extends BasePage {

    private static final By MENU_BUTTON = By.id("react-burger-menu-btn");
    private static final By CLOSE_MENU = By.id("react-burger-cross-btn");
    private static final By INVENTORY_LINK = By.id("inventory-sidebar-link");
    private static final By ABOUT_LINK = By.id("about-sidebar-link");
    private static final By LOGOUT_LINK = By.id("logout-sidebar-link");

    public boolean isMenuOpen() {
        return isDisplayed(CLOSE_MENU);
    }

    public MenuComponent openMenu() {
        click(MENU_BUTTON);
        return this;
    }

    public InventoryPage closeMenuAndNavigateToInventory() {
        click(CLOSE_MENU);
        return new InventoryPage();
    }

    public AboutPage openMenuAndNavigateToAbout() {
        click(MENU_BUTTON);
        click(ABOUT_LINK);
        return new AboutPage();
    }

    public LoginPage openMenuAndLogout() {
        click(MENU_BUTTON);
        click(LOGOUT_LINK);
        return new LoginPage();
    }
}