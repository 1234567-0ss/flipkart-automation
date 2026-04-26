package com.flipkart.pages;

import org.openqa.selenium.By;

/**
 * Page Object for Flipkart's Login Modal/Page.
 *
 * NOTE: Flipkart supports two login flows:
 *   1. Mobile OTP  (default when entering a phone number)
 *   2. Email + Password  (click "Login with password" link after entering email)
 *
 * This page object handles the email + password flow which is suitable for automation.
 */
public class LoginPage extends BasePage {

    // ── Locators ─────────────────────────────────────────────────────────────

    private final By emailOrPhoneField      = By.xpath("//input[@type='text' and contains(@class,'_2IX_2-')]");
    private final By continueButton         = By.xpath("//button[@type='submit']");
    private final By passwordField          = By.xpath("//input[@type='password']");
    private final By loginButton            = By.xpath("//button[@type='submit' and contains(.,'Login')]");
    private final By loginWithPasswordLink  = By.xpath("//a[contains(text(),'Login with password')]");
    private final By errorMessage           = By.xpath("//div[contains(@class,'_3F0j7')]");
    private final By invalidCredentialsMsg  = By.xpath("//div[contains(text(),'incorrect')]");
    private final By forgotPasswordLink     = By.xpath("//a[contains(text(),'Forgot?')]");
    private final By createAccountLink      = By.xpath("//a[contains(text(),'New to Flipkart')]");
    private final By accountMenuAfterLogin  = By.xpath("//div[contains(@class,'_1pHwFO')]");

    // ── Actions ───────────────────────────────────────────────────────────────

    public void enterEmailOrPhone(String value) {
        type(emailOrPhoneField, value);
    }

    public void clickContinue() {
        click(continueButton);
    }

    public void switchToPasswordLogin() {
        if (isDisplayed(loginWithPasswordLink)) {
            click(loginWithPasswordLink);
        }
    }

    public void enterPassword(String password) {
        type(passwordField, password);
    }

    public void clickLogin() {
        click(loginButton);
    }

    /** Full login flow: email → continue → switch to password → enter password → login */
    public void loginWithEmailAndPassword(String email, String password) {
        enterEmailOrPhone(email);
        clickContinue();
        switchToPasswordLogin();
        enterPassword(password);
        clickLogin();
        waitForPageLoad();
    }

    public void clickForgotPassword() {
        click(forgotPasswordLink);
    }

    public void clickCreateAccount() {
        click(createAccountLink);
    }

    // ── Assertions support ────────────────────────────────────────────────────

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessage);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isInvalidCredentialsMessageDisplayed() {
        return isDisplayed(invalidCredentialsMsg);
    }

    public boolean isLoginSuccessful() {
        return isDisplayed(accountMenuAfterLogin);
    }
}
