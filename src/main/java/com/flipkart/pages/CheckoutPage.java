package com.flipkart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for Flipkart's Checkout Page.
 * Covers address selection/entry, payment selection, and order confirmation.
 */
public class CheckoutPage extends BasePage {

    // ── Address section ───────────────────────────────────────────────────────

    private final By addNewAddressBtn   = By.xpath("//div[contains(text(),'Add a new address')]");
    private final By savedAddresses     = By.xpath("//div[@class='_2-riNZ']");
    private final By deliverHereBtn     = By.xpath("(//button[contains(text(),'DELIVER HERE')])[1]");

    // New address form fields
    private final By nameField          = By.xpath("//input[@id='address-input-name']");
    private final By phoneField         = By.xpath("//input[@id='address-input-mobile']");
    private final By pincodeField       = By.xpath("//input[@id='address-input-pincode']");
    private final By localityField      = By.xpath("//input[@id='address-input-locality']");
    private final By addressArea        = By.xpath("//textarea[@id='address-input-address']");
    private final By cityField          = By.xpath("//input[@id='address-input-city']");
    private final By stateDropdown      = By.xpath("//select[@id='address-input-state']");
    private final By saveAndDeliverBtn  = By.xpath("//button[contains(text(),'SAVE AND DELIVER HERE')]");

    // ── Payment section ───────────────────────────────────────────────────────

    private final By codOption          = By.xpath("//span[contains(text(),'Cash on Delivery')]");
    private final By upiOption          = By.xpath("//span[contains(text(),'UPI')]");
    private final By netBankingOption   = By.xpath("//span[contains(text(),'Net Banking')]");
    private final By cardOption         = By.xpath("//span[contains(text(),'Credit/Debit/ATM Card')]");
    private final By continueBtn        = By.xpath("//button[contains(text(),'CONTINUE')]");

    // ── Order confirmation ────────────────────────────────────────────────────

    private final By confirmationMsg    = By.xpath("//span[contains(text(),'Order placed successfully')]");
    private final By orderIdLabel       = By.xpath("//div[@class='_1V7rvX']//span");

    // ── Actions ───────────────────────────────────────────────────────────────

    public void selectFirstSavedAddress() {
        List<WebElement> addresses = driver.findElements(savedAddresses);
        if (!addresses.isEmpty()) {
            addresses.get(0).click();
            click(deliverHereBtn);
            waitForPageLoad();
        }
    }

    public void fillAndSaveNewAddress(String name, String phone, String pincode,
                                       String locality, String address,
                                       String city, String state) {
        click(addNewAddressBtn);
        type(nameField, name);
        type(phoneField, phone);
        type(pincodeField, pincode);
        type(localityField, locality);
        type(addressArea, address);
        type(cityField, city);
        selectByVisibleText(stateDropdown, state);
        click(saveAndDeliverBtn);
        waitForPageLoad();
    }

    public void selectCODPayment() {
        click(codOption);
    }

    public void selectUPIPayment() {
        click(upiOption);
    }

    public void selectNetBankingPayment() {
        click(netBankingOption);
    }

    public void selectCardPayment() {
        click(cardOption);
    }

    public void clickContinue() {
        click(continueBtn);
        waitForPageLoad();
    }

    // ── Assertions support ────────────────────────────────────────────────────

    public boolean isCheckoutPageLoaded() {
        String url = driver.getCurrentUrl();
        return url.contains("checkout") || url.contains("cart");
    }

    public boolean isAddressSectionDisplayed() {
        return isDisplayed(addNewAddressBtn) || isDisplayed(savedAddresses);
    }

    public boolean isOrderConfirmed() {
        return isDisplayed(confirmationMsg);
    }

    public String getOrderId() {
        return isDisplayed(orderIdLabel) ? getText(orderIdLabel) : "";
    }
}
