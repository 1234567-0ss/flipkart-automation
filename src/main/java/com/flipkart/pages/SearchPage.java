package com.flipkart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for Flipkart's Search Results Page.
 * Covers result listing, sorting, and navigating to a product.
 */
public class SearchPage extends BasePage {

    // ── Locators ─────────────────────────────────────────────────────────────

    private final By productCards       = By.xpath("//div[contains(@class,'_1AtVbE')]//div[@data-id]");
    private final By productTitles      = By.xpath("//div[@class='_4rR01T'] | //a[@class='s1Q9rs']");
    private final By sortContainer      = By.xpath("//div[contains(@class,'_1mwKap')]");
    private final By sortLowToHigh      = By.xpath("//li[text()='Price -- Low to High']");
    private final By sortHighToLow      = By.xpath("//li[text()='Price -- High to Low']");
    private final By sortByPopularity   = By.xpath("//li[text()='Popularity']");
    private final By sortByRating       = By.xpath("//li[text()='Rating']");
    private final By sortByNewest       = By.xpath("//li[text()='Newest First']");
    private final By noResultsMessage   = By.xpath("//div[@class='_3XjeLb']");
    private final By nextPageButton     = By.xpath("//span[text()='Next']//ancestor::a");

    // ── Actions ───────────────────────────────────────────────────────────────

    public ProductPage clickOnFirstProduct() {
        List<WebElement> products = driver.findElements(productCards);
        if (!products.isEmpty()) {
            products.get(0).click();
        }
        waitForPageLoad();
        return new ProductPage();
    }

    public ProductPage clickOnProductByIndex(int index) {
        List<WebElement> products = driver.findElements(productCards);
        if (index < products.size()) {
            products.get(index).click();
            waitForPageLoad();
        }
        return new ProductPage();
    }

    public void sortByPriceLowToHigh() {
        click(sortContainer);
        click(sortLowToHigh);
        waitForPageLoad();
    }

    public void sortByPriceHighToLow() {
        click(sortContainer);
        click(sortHighToLow);
        waitForPageLoad();
    }

    public void sortByPopularity() {
        click(sortContainer);
        click(sortByPopularity);
        waitForPageLoad();
    }

    public void sortByRating() {
        click(sortContainer);
        click(sortByRating);
        waitForPageLoad();
    }

    public void sortByNewestFirst() {
        click(sortContainer);
        click(sortByNewest);
        waitForPageLoad();
    }

    public void goToNextPage() {
        click(nextPageButton);
        waitForPageLoad();
    }

    // ── Assertions support ────────────────────────────────────────────────────

    public int getProductCount() {
        return driver.findElements(productCards).size();
    }

    public boolean areProductsDisplayed() {
        return driver.findElements(productCards).size() > 0;
    }

    public boolean isNoResultsDisplayed() {
        return isDisplayed(noResultsMessage);
    }

    public List<String> getAllProductTitles() {
        return driver.findElements(productTitles).stream()
                .map(e -> e.getText().trim())
                .collect(Collectors.toList());
    }

    public String getFirstProductTitle() {
        List<WebElement> titles = driver.findElements(productTitles);
        return titles.isEmpty() ? "" : titles.get(0).getText().trim();
    }
}
