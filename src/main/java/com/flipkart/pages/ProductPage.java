package com.flipkart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for Flipkart's Product Detail Page.
 * Handles product info, size/color selection, Add to Cart, Buy Now, and Wishlist.
 */
public class ProductPage extends BasePage {

    // ── Locators ─────────────────────────────────────────────────────────────

    private final By productTitle       = By.xpath("//span[contains(@class,'B_NuCI')]");
    private final By productPrice       = By.xpath("//div[contains(@class,'_30jeq3 _16Jk6d')]");
    private final By productRating      = By.xpath("//div[contains(@class,'_3LWZlK')]");
    private final By addToCartButton    = By.xpath("//button[contains(@class,'_2KpZ6l') and contains(.,'ADD TO CART')]");
    private final By buyNowButton       = By.xpath("//button[contains(@class,'_2KpZ6l') and contains(.,'BUY NOW')]");
    private final By addToWishlist      = By.xpath("//button[contains(@class,'_2KpZ6l') and contains(@class,'w-TLqP')]");
    private final By outOfStockLabel    = By.xpath("//div[contains(text(),'OUT OF STOCK')]");
    private final By sizeOptions        = By.xpath("//ul[contains(@class,'_28ZAzd')]//li");
    private final By colorOptions       = By.xpath("//ul[@class='AvS4Pb']//li");
    private final By specificationsTab  = By.xpath("//div[contains(@class,'_3mP4sb') and text()='Specifications']");

    // ── Actions ───────────────────────────────────────────────────────────────

    public CartPage clickAddToCart() {
        scrollToElement(addToCartButton);
        click(addToCartButton);
        waitForPageLoad();
        return new CartPage();
    }

    public CheckoutPage clickBuyNow() {
        scrollToElement(buyNowButton);
        click(buyNowButton);
        waitForPageLoad();
        return new CheckoutPage();
    }

    public void clickAddToWishlist() {
        scrollToElement(addToWishlist);
        click(addToWishlist);
    }

    public void selectSizeByIndex(int index) {
        List<WebElement> sizes = driver.findElements(sizeOptions);
        if (index < sizes.size()) {
            sizes.get(index).click();
        }
    }

    public void selectColorByIndex(int index) {
        List<WebElement> colors = driver.findElements(colorOptions);
        if (index < colors.size()) {
            colors.get(index).click();
        }
    }

    public void viewSpecifications() {
        scrollToElement(specificationsTab);
        click(specificationsTab);
    }

    // ── Assertions support ────────────────────────────────────────────────────

    public String getProductTitle() {
        return getText(productTitle);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public String getProductRating() {
        return getText(productRating);
    }

    public boolean isAddToCartButtonDisplayed() {
        return isDisplayed(addToCartButton);
    }

    public boolean isBuyNowButtonDisplayed() {
        return isDisplayed(buyNowButton);
    }

    public boolean isOutOfStock() {
        return isDisplayed(outOfStockLabel);
    }
}
