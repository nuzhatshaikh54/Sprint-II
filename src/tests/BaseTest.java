package com.shop.tests;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get(new File("practiceshop.html").toURI().toString());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    // ---------- short helper methods used by all tests ----------

    void click(String id) {
        driver.findElement(By.id(id)).click();
    }

    void type(String id, String text) {
        driver.findElement(By.id(id)).sendKeys(text);
    }

    void verifyText(String id, String expected) {
        Assert.assertEquals(driver.findElement(By.id(id)).getText(), expected);
    }

    void login() {
        type("username", "student");
        type("password", "test123");
        click("login-button");
    }
}
