package com.flipkart.stepdefinitions;

import com.flipkart.pages.HomePage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class HomeSteps {

    private HomePage homePage;

    @Given("I am on the Flipkart homepage")
    public void openHomePage() {
        homePage = new HomePage();
        homePage.navigateToHomePage();
    }

    @Then("the page title should contain {string}")
    public void verifyPageTitle(String expectedTitlePart) {
        String actualTitle = homePage.getPageTitle();
        Assert.assertTrue(actualTitle.toLowerCase().contains(expectedTitlePart.toLowerCase()),
                "Page title '" + actualTitle + "' does not contain '" + expectedTitlePart + "'");
    }

    @When("I search for {string}")
    public void searchForProduct(String productName) {
        homePage.searchProduct(productName);
    }
}
