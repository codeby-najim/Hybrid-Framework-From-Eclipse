package com.qa.base;

import java.io.FileInputStream;

import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

/**
 * BaseTest: simple WebDriver bootstrap that reads from src/test/resources/config.properties.
 * Notes: Put your chromedriver.exe path in config.properties (chrome.driver.path) or
 * ensure chromedriver is on PATH. This is intentionally minimal so it fits different pom setups.
 */
public class BaseTest {
    protected WebDriver driver;
    protected Properties prop = new Properties();

    @BeforeClass(alwaysRun = true)
    public void loadConfig() throws Exception {
        try (InputStream in = new FileInputStream("src/test/resources/config.properties")) {
            prop.load(in);
        }
    }

    @BeforeMethod(alwaysRun = true)
    @Parameters({"headless"})
    public void setUp(@Optional("false") String headless) {
        // Use WebDriverManager to download and set up the matching ChromeDriver binary
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        if ("true".equalsIgnoreCase(headless) || "true".equalsIgnoreCase(prop.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
        }

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        String baseUrl = prop.getProperty("base.url", "https://www.ashleyfurniture.com/");
        driver.get(baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
