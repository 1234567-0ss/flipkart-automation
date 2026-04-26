package com.flipkart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for Flipkart's Shopping Cart page (/viewcart).
 * Handles item listing, quantity updates, item removal, and checkout navigation.
 */
public class CartPage extends BasePage {

    // ── Locators ─────────────────────────────────────────────────────────────

    private final By cartItems          = By.xpath("//div[@class='_3Nn7wh']");
    private final By cartItemTitles     = By.xpath("//div[@class='_2s54gb']//a");
    private final By totalPrice         = By.xpath("//div[contains(@class,'_3h4CN-')]//td[last()]");
    private final By increaseQtyBtn     = By.xpath("(//button[text()='+'])[1]");
    private final By decreaseQtyBtn     = By.xpath("(//button[text()='-'])[1]");
    private final By quantityValue      = By.xpath("//div[@class='_1Vwd-r']//span[@class='_1cMsPN']");
    private final By removeButton       = By.xpath("(//span[contains(text(),'Remove')])[1]");
    private final By saveForLaterBtn    = By.xpath("(//span[contains(text(),'Save for later')])[1]");
    private final By emptyCartImg       = By.xpath("//div[@class='_2dCX9K']//img");
    private final By placeOrderButton   = By.xpath("//button[contains(text(),'PLACE ORDER')]");

    // ── Actions ───────────────────────────────────────────────────────────────

    public CheckoutPage clickPlaceOrder() {
        click(placeOrderButton);
        waitForPageLoad();
        return new CheckoutPage();
    }

    public void increaseQuantity() {
        click(increaseQtyBtn);
        waitForPageLoad();
    }

    public void decreaseQuantity() {
        click(decreaseQtyBtn);
        waitForPageLoad();
    }

    public void removeFirstItem() {
        click(removeButton);
        waitForPageLoad();
    }

    public void saveFirstItemForLater() {
        click(saveForLaterBtn);
        waitForPageLoad();
    }

    // ── Assertions support ────────────────────────────────────────────────────

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public boolean isCartEmpty() {
        return isDisplayed(emptyCartImg) || driver.findElements(cartItems).isEmpty();
    }

    public String getTotalPrice() {
        return isDisplayed(totalPrice) ? getText(totalPrice) : "";
    }

    public String getQuantity() {
        return isDisplayed(quantityValue) ? getText(quantityValue) : "0";
    }

    public List<String> getCartItemTitles() {
        return driver.findElements(cartItemTitles).stream()
                .map(e -> e.getText().trim())
                .collect(Collectors.toList());
    }

    public boolean isProductInCart(String productName) {
        return getCartItemTitles().stream()
                .anyMatch(title -> title.toLowerCase().contains(productName.toLowerCase()));
    }
}
