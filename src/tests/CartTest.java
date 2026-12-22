package com.shop.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test(priority = 1)
    public void addItemsToCart() {
        login();
        click("add-book");
        click("add-book");
        click("add-mug");
        verifyText("qty-book", "2");
        verifyText("cart-count", "3");
    }

    @Test(priority = 2)
    public void minusButtonRemovesItem() {
        login();
        click("add-bag");
        click("remove-bag");
        verifyText("qty-bag", "0");
        Assert.assertFalse(driver.findElement(By.id("remove-bag")).isEnabled());
    }

    @Test(priority = 3)
    public void removeItemFromCheckout() {
        login();
        click("add-book");   // Rs100
        click("add-mug");    // Rs80
        click("cart-link");
        verifyText("cart-total", "180");
        click("remove-item-book");
        verifyText("cart-total", "80");
    
    }
}
