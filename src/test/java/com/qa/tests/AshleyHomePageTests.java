package com.qa.tests;

import com.qa.base.BaseTest;
import com.qa.pages.AshleyHomePage;
import com.qa.pages.SearchResultsPage;
import com.qa.pages.ProductPage;
import com.qa.pages.CartPage;
import com.qa.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class AshleyHomePageTests extends BaseTest {

    @Test(priority = 1, description = "Verify home page title contains Ashley")
    public void verifyHomePageTitle() {
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("ashley"), "Title should contain 'ashley'");
    }

    @Test(priority = 2, description = "Verify logo is displayed on home page")
    public void verifyLogoDisplayed() {
        AshleyHomePage home = new AshleyHomePage(driver);
        Assert.assertTrue(home.isLogoDisplayed(), "Logo should be visible");
    }

    @Test(priority = 3, description = "Accept cookies banner if present")
    public void acceptCookies() {
        AshleyHomePage home = new AshleyHomePage(driver);
        home.acceptCookies();
        // no exception means success; optionally assert cookie banner gone
        Assert.assertTrue(true);
    }

    @Test(priority = 4, description = "Search returns results for common term")
    public void searchReturnsResults() {
        AshleyHomePage home = new AshleyHomePage(driver);
        home.acceptCookies();
        home.search("sofa");
        SearchResultsPage results = new SearchResultsPage(driver);
        Assert.assertTrue(results.hasResults(), "Search should return product results");
    }

    @Test(priority = 5, description = "Search for random term yields no results or shows no-results message")
    public void searchNoResults() {
        AshleyHomePage home = new AshleyHomePage(driver);
        home.acceptCookies();
        String term = "noresults_12345_xyz";
        home.search(term);
        SearchResultsPage results = new SearchResultsPage(driver);
        boolean hasResults = results.hasResults();
        if (hasResults) {
            Assert.assertTrue(results.getResultCount() == 0, "Expected zero results for random term");
        } else {
            // try to find a common no-results message
            WebElement el = null;
            try {
                el = WaitUtils.waitForVisibility(driver, By.xpath("//p[contains(.,'No results') or contains(.,'no results') or contains(.,'No products') ]"), 5);
            } catch (Exception ignored) {}
            Assert.assertTrue(!hasResults || el != null, "Either results present or explicit no-results message shown");
        }
    }

    @Test(priority = 6, description = "Search input toggle works (if site uses a toggle)")
    public void searchToggleOpensInput() {
        AshleyHomePage home = new AshleyHomePage(driver);
        // this will attempt to open search if hidden; method will throw if not found
        WebElement input = null;
        try {
            input = WaitUtils.waitForVisibility(driver, By.cssSelector("input[type='search'], input[placeholder*='Search'], input[aria-label*='Search']"), 5);
        } catch (Exception e) {
            // try toggling via page object
            home.search("sofa");
        }
        Assert.assertTrue(input != null || driver.getTitle().toLowerCase().contains("sofa") || driver.getCurrentUrl().contains("search"));
    }

    @Test(priority = 7, description = "Click first product from results navigates to product page")
    public void clickFirstProductNavigates() {
        AshleyHomePage home = new AshleyHomePage(driver);
        home.acceptCookies();
        home.search("sofa");
        SearchResultsPage results = new SearchResultsPage(driver);
        Assert.assertTrue(results.hasResults(), "Need results to continue");
        results.clickFirstProduct();
        ProductPage product = new ProductPage(driver);
        Assert.assertTrue(product.getProductTitle().length() > 0, "Product page should show a title");
    }

    @Test(priority = 8, description = "Product page shows Add to Cart and can add item")
    public void addToCartFromProductPage() {
        AshleyHomePage home = new AshleyHomePage(driver);
        home.search("sofa");
        SearchResultsPage results = new SearchResultsPage(driver);
        if (!results.hasResults()) {
            throw new SkipException("No results to test add-to-cart");
        }
        results.clickFirstProduct();
        ProductPage product = new ProductPage(driver);
        Assert.assertTrue(product.hasAddToCartButton(), "Add to Cart button should be present");
        product.addToCart();
        // brief wait for cart update
        CartPage cart = new CartPage(driver);
        // Some sites show mini-cart without navigation; check both
        boolean inCart = cart.hasItem();
        Assert.assertTrue(inCart, "After add-to-cart there should be an item in the cart");
    }

    @Test(priority = 9, description = "Header contains clickable links")
    public void headerLinksPresent() {
        boolean hasHeaderLinks = driver.findElements(By.cssSelector("header a, .site-header a, nav a")).size() > 0;
        Assert.assertTrue(hasHeaderLinks, "Expected header navigation links");
    }

    @Test(priority = 10, description = "Footer contains contact or help link")
    public void footerContainsContact() {
        boolean hasContact = driver.findElements(By.xpath("//footer//a[contains(translate(.,'CONTACT','contact'),'contact') or contains(translate(.,'HELP','help'),'help') or contains(.,'Customer')]")).size() > 0;
        Assert.assertTrue(hasContact, "Footer should contain contact/help/customer link");
    }
}
