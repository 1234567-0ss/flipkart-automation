package com.flipkart.stepdefinitions;

import com.flipkart.pages.*;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class PurchaseSteps {

    private HomePage homePage;
    private SearchPage searchPage;
    private ProductPage productPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @When("I add {string} to cart and proceed to checkout")
    public void addToCartAndCheckout(String productName) {
        homePage = new HomePage();
        homePage.navigateToHomePage();
        homePage.searchProduct(productName);
        searchPage = new SearchPage();
        productPage = searchPage.clickOnFirstProduct();
        cartPage = productPage.clickAddToCart();
        checkoutPage = cartPage.clickPlaceOrder();
    }

    @When("I click Buy Now for {string}")
    public void clickBuyNow(String productName) {
        homePage = new HomePage();
        homePage.navigateToHomePage();
        homePage.searchProduct(productName);
        searchPage = new SearchPage();
        productPage = searchPage.clickOnFirstProduct();
        checkoutPage = productPage.clickBuyNow();
    }

    @Then("I should be on the checkout page")
    public void verifyOnCheckoutPage() {
        Assert.assertTrue(checkoutPage.isCheckoutPageLoaded(),
                "Expected to be on checkout page but URL didn't match.");
    }

    @Then("I should see address selection options")
    public void verifyAddressSection() {
        Assert.assertTrue(checkoutPage.isAddressSectionDisplayed(),
                "Address section should be visible on checkout.");
    }

    @When("I select a saved delivery address")
    public void selectSavedAddress() {
        checkoutPage.selectFirstSavedAddress();
    }

    @When("I select COD as payment method")
    public void selectCODPayment() {
        checkoutPage.selectCODPayment();
    }

    @When("I continue to the payment step")
    public void continueToPayment() {
        checkoutPage.clickContinue();
    }
}
