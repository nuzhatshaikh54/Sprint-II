package com.shop.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void validLogin() {
        login();
        Assert.assertTrue(driver.findElement(By.id("shop-page")).isDisplayed());
    }

    @DataProvider(name = "wrongLogins")
    public Object[][] wrongLogins() {
        return new Object[][] {
            {"wrong",   "test123", "Invalid username or password"},
            {"student", "wrong",   "Invalid username or password"},
            {"",        "",        "Username and password are required"}
        };
    }

    @Test(dataProvider = "wrongLogins", priority = 2)
    public void invalidLogin(String user, String pass, String message) {
        type("username", user);
        type("password", pass);
        click("login-button");
        verifyText("login-error", message);
    }
}
