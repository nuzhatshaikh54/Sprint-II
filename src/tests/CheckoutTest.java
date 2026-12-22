package com.shop.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    // login, add one laptop bag, open the checkout page
    void goToCheckout() {
        login();
        click("add-bag");
        click("cart-link");
    }

    // fill the form with the given email
    void fillForm(String email) {
        type("first-name", "Rahul");
        type("last-name", "Sharma");
        type("email", email);
        new Select(driver.findElement(By.id("state"))).selectByVisibleText("Maharashtra");
        click("terms");
    }

    @Test(priority = 1)
    public void completePurchase() {
        goToCheckout();
        fillForm("rahul@gmail.com");
        click("delivery-express");
        click("place-order");
        verifyText("confirmation-title", "Order placed successfully");
    }

    @Test(priority = 2)
    public void emptyFieldsValidation() {
        goToCheckout();
        click("place-order");
        verifyText("form-error", "Please fill all mandatory fields");
    }

    @Test(priority = 3)
    public void invalidEmailValidation() {
        goToCheckout();
        fillForm("invalid-email");
        click("place-order");
        verifyText("form-error", "Please enter a valid email address");
    }
}
