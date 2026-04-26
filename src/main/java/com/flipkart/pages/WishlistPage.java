package com.flipkart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for Flipkart's Wishlist page.
 * Handles item listing, move-to-cart, and removal.
 */
public class WishlistPage extends BasePage {

    // ── Locators ─────────────────────────────────────────────────────────────

    private final By wishlistItems      = By.xpath("//div[@class='MIbt55']");
    private final By wishlistTitles     = By.xpath("//div[@class='_4rR01T']");
    private final By emptyWishlistMsg   = By.xpath("//span[contains(text(),'Your wishlist is empty')]");
    private final By moveToCartBtns     = By.xpath("//button[contains(text(),'MOVE TO CART')]");
    private final By removeButtons      = By.xpath("//div[@title='Remove']");

    // ── Actions ───────────────────────────────────────────────────────────────

    public CartPage moveFirstItemToCart() {
        List<WebElement> buttons = driver.findElements(moveToCartBtns);
        if (!buttons.isEmpty()) {
            buttons.get(0).click();
            waitForPageLoad();
        }
        return new CartPage();
    }

    public void removeFirstItem() {
        List<WebElement> buttons = driver.findElements(removeButtons);
        if (!buttons.isEmpty()) {
            buttons.get(0).click();
            waitForPageLoad();
        }
    }

    // ── Assertions support ────────────────────────────────────────────────────

    public int getWishlistItemCount() {
        return driver.findElements(wishlistItems).size();
    }

    public boolean isWishlistEmpty() {
        return isDisplayed(emptyWishlistMsg) || driver.findElements(wishlistItems).isEmpty();
    }

    public List<String> getWishlistItemTitles() {
        return driver.findElements(wishlistTitles).stream()
                .map(e -> e.getText().trim())
                .collect(Collectors.toList());
    }

    public boolean isProductInWishlist(String productName) {
        return getWishlistItemTitles().stream()
                .anyMatch(t -> t.toLowerCase().contains(productName.toLowerCase()));
    }
}
