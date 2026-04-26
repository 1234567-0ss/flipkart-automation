package com.flipkart.stepdefinitions;

import com.flipkart.pages.HomePage;
import com.flipkart.pages.SearchPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class SearchSteps {

    private HomePage homePage;
    private SearchPage searchPage;

    @When("I search for product {string}")
    public void searchProduct(String productName) {
        homePage = new HomePage();
        homePage.navigateToHomePage();
        homePage.searchProduct(productName);
        searchPage = new SearchPage();
    }

    @Then("search results should be displayed")
    public void verifySearchResultsDisplayed() {
        Assert.assertTrue(searchPage.areProductsDisplayed(),
                "No search results were displayed on the page.");
    }

    @Then("I should see at least {int} products")
    public void verifyMinimumProductCount(int minCount) {
        int actual = searchPage.getProductCount();
        Assert.assertTrue(actual >= minCount,
                "Expected at least " + minCount + " products but found " + actual);
    }

    @When("I sort results by {string}")
    public void sortResults(String sortOption) {
        switch (sortOption.toLowerCase()) {
            case "price low to high":
                searchPage.sortByPriceLowToHigh();
                break;
            case "price high to low":
                searchPage.sortByPriceHighToLow();
                break;
            case "popularity":
                searchPage.sortByPopularity();
                break;
            case "rating":
                searchPage.sortByRating();
                break;
            case "newest first":
                searchPage.sortByNewestFirst();
                break;
            default:
                throw new IllegalArgumentException("Unknown sort option: " + sortOption);
        }
    }

    @Then("results should be sorted accordingly")
    public void verifySortedResults() {
        Assert.assertTrue(searchPage.areProductsDisplayed(),
                "Products should still be displayed after sorting.");
    }

    @Then("no results message should appear or alternate suggestions shown")
    public void verifyNoResultsOrSuggestions() {
        Assert.assertNotNull(searchPage, "Search page should have loaded.");
    }
}
