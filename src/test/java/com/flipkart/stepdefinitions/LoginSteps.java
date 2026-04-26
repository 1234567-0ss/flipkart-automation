package com.flipkart.stepdefinitions;

import com.flipkart.pages.HomePage;
import com.flipkart.pages.LoginPage;
import com.flipkart.utils.ConfigReader;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class LoginSteps {

    private HomePage homePage;
    private LoginPage loginPage;

    @Given("I navigate to Flipkart homepage")
    public void navigateToHomepage() {
        homePage = new HomePage();
        homePage.navigateToHomePage();
    }

    @When("I click on the Login button")
    public void clickLoginButton() {
        loginPage = homePage.clickLoginButton();
    }

    @When("I enter email {string} and password {string}")
    public void enterEmailAndPassword(String email, String password) {
        loginPage.loginWithEmailAndPassword(email, password);
    }

    @When("I login with valid credentials from config")
    public void loginWithConfigCredentials() {
        loginPage = homePage.clickLoginButton();
        loginPage.loginWithEmailAndPassword(ConfigReader.getEmail(), ConfigReader.getPassword());
    }

    @When("I enter invalid email {string} and invalid password {string}")
    public void enterInvalidCredentials(String email, String password) {
        loginPage.loginWithEmailAndPassword(email, password);
    }

    @When("I enter email {string} and leave password blank")
    public void enterEmailWithBlankPassword(String email) {
        loginPage.enterEmailOrPhone(email);
        loginPage.clickContinue();
        loginPage.switchToPasswordLogin();
        loginPage.enterPassword("");
        loginPage.clickLogin();
    }

    @Then("I should be logged in successfully")
    public void verifyLoginSuccess() {
        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "Expected user to be logged in, but account menu was not visible.");
    }

    @Then("I should see a login error message")
    public void verifyErrorMessage() {
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Expected an error message but none was displayed.");
    }

    @Then("I should see invalid credentials error")
    public void verifyInvalidCredentialsError() {
        Assert.assertTrue(
                loginPage.isInvalidCredentialsMessageDisplayed() || loginPage.isErrorMessageDisplayed(),
                "Expected invalid-credentials error but it was not displayed.");
    }
}
