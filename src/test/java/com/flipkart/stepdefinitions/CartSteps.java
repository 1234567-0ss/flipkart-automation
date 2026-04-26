package com.flipkart.stepdefinitions;

import com.flipkart.pages.*;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class CartSteps {

    private HomePage homePage;
    private SearchPage searchPage;
    private ProductPage productPage;
    private CartPage cartPage;

    @When("I search and add {string} to cart")
    public void searchAndAddToCart(String productName) {
        homePage = new HomePage();
        homePage.navigateToHomePage();
        homePage.searchProduct(productName);
        searchPage = new SearchPage();
        productPage = searchPage.clickOnFirstProduct();
        cartPage = productPage.clickAddToCart();
    }

    @Then("the product should be added to cart")
    public void verifyProductAddedToCart() {
        Assert.assertFalse(cartPage.isCartEmpty(),
                "Cart should not be empty after adding a product.");
        Assert.assertTrue(cartPage.getCartItemCount() > 0,
                "Cart item count should be greater than 0.");
    }

    @When("I navigate to the cart")
    public void navigateToCart() {
        homePage = new HomePage();
        cartPage = homePage.clickCartIcon();
    }

    @When("I increase the quantity of the first cart item")
    public void increaseQuantity() {
        cartPage.increaseQuantity();
    }

    @Then("the item quantity should be updated")
    public void verifyQuantityUpdated() {
        Assert.assertNotNull(cartPage.getQuantity(), "Quantity display should be visible.");
    }

    @When("I remove the first item from cart")
    public void removeItemFromCart() {
        cartPage.removeFirstItem();
    }

    @Then("the cart should be empty")
    public void verifyCartEmpty() {
        Assert.assertTrue(cartPage.isCartEmpty() || cartPage.getCartItemCount() == 0,
                "Cart should be empty after removing all items.");
    }

    @Then("the total price should be displayed")
    public void verifyTotalPrice() {
        String price = cartPage.getTotalPrice();
        Assert.assertNotNull(price, "Total price should be displayed.");
        Assert.assertFalse(price.isEmpty(), "Total price should not be blank.");
    }
}
