package com.flipkart.pages;

import com.flipkart.utils.ConfigReader;
import com.flipkart.utils.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Base Page — all Page Object classes extend this.
 * Provides reusable wrappers for common Selenium interactions
 * with built-in explicit waits to keep tests stable.
 */
public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;

    public BasePage() {
        this.driver  = DriverManager.getDriver();
        this.wait    = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }

    // ── Wait helpers ──────────────────────────────────────────────────────────

    protected WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected List<WebElement> waitForAllVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    protected boolean waitForUrlContains(String urlPart) {
        return wait.until(ExpectedConditions.urlContains(urlPart));
    }

    // ── Interactions ─────────────────────────────────────────────────────────

    protected void click(By locator) {
        waitForClickable(locator).click();
    }

    protected void clickWithJS(By locator) {
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    protected void type(By locator, String text) {
        WebElement el = waitForVisibility(locator);
        el.clear();
        el.sendKeys(text);
    }

    protected void pressKey(By locator, Keys key) {
        waitForVisibility(locator).sendKeys(key);
    }

    protected void hoverOver(By locator) {
        actions.moveToElement(waitForVisibility(locator)).perform();
    }

    protected void selectByVisibleText(By locator, String text) {
        new Select(waitForVisibility(locator)).selectByVisibleText(text);
    }

    // ── Getters ───────────────────────────────────────────────────────────────

    protected String getText(By locator) {
        return waitForVisibility(locator).getText().trim();
    }

    protected String getAttribute(By locator, String attribute) {
        return waitForVisibility(locator).getAttribute(attribute);
    }

    protected boolean isDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    // ── Scroll / JS helpers ──────────────────────────────────────────────────

    protected void scrollToElement(By locator) {
        WebElement el = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior:'smooth',block:'center'});", el);
    }

    protected void scrollDown() {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500);");
    }

    protected void waitForPageLoad() {
        wait.until(wd -> ((JavascriptExecutor) wd)
                .executeScript("return document.readyState").equals("complete"));
    }
}
