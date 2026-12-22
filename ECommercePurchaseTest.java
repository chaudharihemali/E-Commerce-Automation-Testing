
package com.ecommerce.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.ProductPage;
import com.ecommerce.pages.CartPage;
import com.ecommerce.pages.CheckOutPage;

public class ECommercePurchaseTest {

    WebDriver driver;

    LoginPage loginPage;
    ProductPage productsPage;
    CartPage cartPage;
    CheckOutPage checkoutPage;

    @BeforeClass
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
        productsPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckOutPage(driver);
    }

    @Test
    public void purchaseProductTest() {

        // Step 1: Login
        loginPage.login("standard_user", "secret_sauce");

        // Step 2: Verify Products Page
        Assert.assertEquals(
            productsPage.getPageTitle(), "Products");

        // Step 3: Add Product to Cart
        productsPage.addBackpackToCart();

        // Step 4: Open Cart
        productsPage.openCart();

        // Step 5: Verify Cart Item
        Assert.assertEquals(
            cartPage.getCartItemName(),
            "Sauce Labs Backpack");

        // Step 6: Click Checkout
        cartPage.clickCheckout();

        // Step 7: Enter Customer Details
        checkoutPage.enterShippingDetails(
            "Hemali", "Chaudhari", "401202");

        // Step 8: Finish Order
        checkoutPage.finishOrder();

        // Step 9: Verify Order Confirmation
        Assert.assertEquals(
            checkoutPage.getOrderConfirmationText(),
            "Thank you for your order!");

        System.out.println("E-Commerce Purchase Test Passed!");
    }

    @AfterClass
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
