package com.qa.pages;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Lightweight Page Object for Ashley Furniture home page. Selectors are best-effort and may
 * require adjustment if the site markup changes.
 */
public class AshleyHomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    public AshleyHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Generic search input (attempts a few common selectors)
    private WebElement findSearchInput() {
        By[] candidates = new By[] {
                By.cssSelector("input[type='search']"),
                By.cssSelector("input[placeholder*='Search']"),
                By.cssSelector("input[aria-label*='Search']"),
                By.id("search"),
                By.cssSelector("input[name='q']")
        };

        for (By b : candidates) {
            try {
                WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(b));
                if (el.isDisplayed() && el.isEnabled()) {
                    return el;
                }
            } catch (Exception ignored) {
            }
        }

        // If inputs are present but not interactable, try opening any search toggle/button then retry
        By[] toggles = new By[] {
                By.cssSelector("button[aria-label*='Search']"),
                By.cssSelector("button.search-toggle"),
                By.cssSelector("button.site-header__search-toggle"),
                By.cssSelector("button[aria-label*='open']")
        };
        for (By t : toggles) {
            try {
                WebElement toggle = driver.findElement(t);
                if (toggle.isDisplayed() && toggle.isEnabled()) {
                    try { toggle.click(); } catch (Exception ignore) {}
                    // retry finding input
                    for (By b : candidates) {
                        try {
                            WebElement el = wait.until(ExpectedConditions.elementToBeClickable(b));
                            if (el.isDisplayed() && el.isEnabled()) {
                                return el;
                            }
                        } catch (Exception ignored) {
                        }
                    }
                }
            } catch (Exception ignored) {
            }
        }
        // last resort: try a broad input element
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[type='text']")));
        } catch (Exception e) {
            throw new NoSuchElementException("No search input found using common selectors");
        }
    }

    public void acceptCookies() {
        // try a few common cookie button selectors
        try {
            By[] candidates = new By[]{
                    By.cssSelector("button[aria-label*='accept']"),
                    By.xpath("//button[contains(text(),'Accept') or contains(text(),'ACCEPT') or contains(text(),'Accept All')]")
            };
            for (By b : candidates) {
                try {
                    WebElement el = wait.until(ExpectedConditions.elementToBeClickable(b));
                    el.click();
                    return;
                } catch (Exception ignore) {
                }
            }
        } catch (Exception ignore) {
        }
    }

    public void search(String term) {
        WebElement input = findSearchInput();
        input.clear();
        input.sendKeys(term);
        input.sendKeys(Keys.ENTER);

        // wait until results page appears: title or url contains term or product elements are visible
        final String lowerTerm = term.toLowerCase();
        wait.until(d -> d.getTitle().toLowerCase().contains(lowerTerm)
                || d.getCurrentUrl().toLowerCase().contains("search")
                || d.findElements(By.cssSelector(".product, .product-tile, .product-list, .search-results, .product-grid")).size() > 0);
    }

    public boolean isLogoDisplayed() {
        try {
            WebElement logo = driver.findElement(By.cssSelector("a.site-header__logo, a.logo, a.site-logo"));
            return logo.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
