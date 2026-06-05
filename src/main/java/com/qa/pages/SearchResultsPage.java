package com.qa.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchResultsPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By productTiles = By.cssSelector(".product, .product-tile, .product-listing, .product-grid, .product-card");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean hasResults() {
        try {
            List<WebElement> els = driver.findElements(productTiles);
            return els.size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public int getResultCount() {
        try {
            return driver.findElements(productTiles).size();
        } catch (Exception e) {
            return 0;
        }
    }

    public void clickFirstProduct() {
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(productTiles, 0));
        WebElement first = driver.findElements(productTiles).get(0);
        first.click();
    }
}
