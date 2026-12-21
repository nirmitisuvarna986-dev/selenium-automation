
package com.ecommerce.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

public class CheckoutTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void verifyCheckout() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("user-name")
        )).sendKeys("standard_user");

        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("add-to-cart-sauce-labs-backpack")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
            By.className("shopping_cart_link")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("checkout")
        )).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("first-name")
        )).sendKeys("Test");

        driver.findElement(By.id("last-name"))
              .sendKeys("User");

        driver.findElement(By.id("postal-code"))
              .sendKeys("401303");

        driver.findElement(By.id("continue")).click();

        String heading = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("title")
            )
        ).getText();

        Assert.assertEquals(heading, "Checkout: Overview");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
