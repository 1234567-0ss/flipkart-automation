package com.flipkart.stepdefinitions;

import com.flipkart.pages.*;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class WishlistSteps {

    private HomePage homePage;
    private SearchPage searchPage;
    private ProductPage productPage;
    private CartPage cartPage;
    private WishlistPage wishlistPage;

    @When("I add {string} to wishlist")
    public void addProductToWishlist(String productName) {
        homePage = new HomePage();
        homePage.navigateToHomePage();
        homePage.searchProduct(productName);
        searchPage = new SearchPage();
        productPage = searchPage.clickOnFirstProduct();
        productPage.clickAddToWishlist();
    }

    @When("I navigate to my wishlist")
    public void navigateToWishlist() {
        homePage = new HomePage();
        wishlistPage = homePage.clickWishlistIcon();
    }

    @Then("the product should be in my wishlist")
    public void verifyProductInWishlist() {
        Assert.assertFalse(wishlistPage.isWishlistEmpty(),
                "Wishlist should not be empty after adding a product.");
        Assert.assertTrue(wishlistPage.getWishlistItemCount() > 0,
                "Wishlist should have at least one item.");
    }

    @When("I move the first wishlist item to cart")
    public void moveWishlistItemToCart() {
        cartPage = wishlistPage.moveFirstItemToCart();
    }

    @Then("the moved item should appear in cart")
    public void verifyItemMovedToCart() {
        Assert.assertFalse(cartPage.isCartEmpty(),
                "Cart should contain the item moved from wishlist.");
    }

    @When("I remove the first item from my wishlist")
    public void removeItemFromWishlist() {
        wishlistPage.removeFirstItem();
    }

    @Then("my wishlist should be empty")
    public void verifyWishlistEmpty() {
        Assert.assertTrue(wishlistPage.isWishlistEmpty() || wishlistPage.getWishlistItemCount() == 0,
                "Wishlist should be empty after removing all items.");
    }
}
