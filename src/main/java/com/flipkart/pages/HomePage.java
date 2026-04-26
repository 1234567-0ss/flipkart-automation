package com.flipkart.pages;

import com.flipkart.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

/**
 * Page Object for Flipkart's Home Page.
 * Handles navigation, search, and header-level interactions.
 */
public class HomePage extends BasePage {

    // ── Locators ─────────────────────────────────────────────────────────────

    private final By searchBox          = By.name("q");
    private final By loginButton        = By.xpath("//a[contains(@class,'_2AkmmA') and .//span[text()='Login']]");
    private final By loginPopupClose    = By.xpath("//button[contains(@class,'_2doB4z')]");
    private final By cartIcon           = By.xpath("//a[@href='/viewcart']");
    private final By wishlistIcon       = By.xpath("//span[text()='Wishlist']//ancestor::a");
    private final By userAccountMenu    = By.xpath("//div[contains(@class,'_1pHwFO')]");

    // ── Actions ───────────────────────────────────────────────────────────────

    public void navigateToHomePage() {
        driver.get(ConfigReader.getBaseUrl());
        waitForPageLoad();
        closeLoginPopupIfPresent();
    }

    /** Flipkart shows a login popup on first visit — dismiss it if it appears. */
    public void closeLoginPopupIfPresent() {
        try {
            Thread.sleep(2000);
            if (isDisplayed(loginPopupClose)) {
                click(loginPopupClose);
            }
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        } catch (Exception ignored) { }
    }

    public void searchProduct(String productName) {
        type(searchBox, productName);
        pressKey(searchBox, Keys.ENTER);
        waitForPageLoad();
    }

    public LoginPage clickLoginButton() {
        click(loginButton);
        return new LoginPage();
    }

    public CartPage clickCartIcon() {
        click(cartIcon);
        waitForPageLoad();
        return new CartPage();
    }

    public WishlistPage clickWishlistIcon() {
        click(wishlistIcon);
        waitForPageLoad();
        return new WishlistPage();
    }

    // ── Assertions support ────────────────────────────────────────────────────

    public boolean isUserLoggedIn() {
        return isDisplayed(userAccountMenu);
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
