package com.qa.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.base.BaseTest;
import com.qa.pages.AshleyHomePage;

public class AshleyHomePageTest extends BaseTest {

    @Test(description = "Open Ashley home page, accept cookies, verify title and perform a search")
    public void homePageTitleAndSearchTest() {
        AshleyHomePage home = new AshleyHomePage(driver);
        try {
            System.out.println("Checking for the 'STAY ON SITE' geolocation popup...");
            
            // Locate the element using the data-testid attribute from your screenshot
          WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement stayOnSiteBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[@data-testid='stay-on-site']"))
            );
            
            stayOnSiteBtn.click();
            System.out.println("Popup detected and successfully bypassed!");
            
        } catch (org.openqa.selenium.TimeoutException e) {
            // If the popup doesn't appear within 5 seconds, it catches the timeout and moves on
            System.out.println("Popup did not appear. Proceeding with regular automation workflow.");
        }
        home.acceptCookies();

        String title = driver.getTitle();
        Assert.assertTrue(title.toLowerCase().contains("ashley"), "Title should contain 'ashley' but was: " + title);

        home.search("sofa");

        // Basic check that we navigated to search/results page or title updated
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("search") || driver.getTitle().toLowerCase().contains("sofa"),
                "Search did not navigate to expected results (url=" + currentUrl + ", title=" + driver.getTitle() + ")");
    }
}
