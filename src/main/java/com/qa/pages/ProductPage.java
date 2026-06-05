package com.qa.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By addToCartBtn = By.cssSelector("button.add-to-cart, button.add-to-bag, button#add-to-cart");
    private By productTitle = By.cssSelector("h1, .product-title, .product-name");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean hasAddToCartButton() {
        try {
            WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartBtn));
            return btn.isDisplayed() && btn.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    public void addToCart() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
        btn.click();
    }

    public String getProductTitle() {
        try {
            WebElement t = wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));
            return t.getText();
        } catch (Exception e) {
            return "";
        }
    }
}
