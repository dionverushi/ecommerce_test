package com.ecommerce.test.tests;

import com.ecommerce.test.base.BaseTest;
import com.ecommerce.test.pages.*;
import com.ecommerce.test.utils.CredentialsManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test(description = "Verify checkout process with product details")
    public void testCheckoutProcess() {
        HomePage homePage = new HomePage(driver);
        
        // Login with saved credentials
        String email = CredentialsManager.getEmail();
        String password = CredentialsManager.getPassword();
        
        if (email == null || password == null) {
            // Fallback to config if no saved credentials
            email = config.getProperty("test.email");
            password = config.getProperty("test.password");
            System.out.println("⚠ Using fallback credentials from config.properties");
        } else {
            System.out.println("Using saved credentials from last signup");
        }
        
        LoginPage loginPage = homePage.clickLoginLink();
        loginPage.login(email, password);
        
        // Wait for login
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Navigate to products and add to cart
        homePage = new HomePage(driver);
        ProductsPage productsPage = homePage.clickProductsLink();
        
        String productName = productsPage.getFirstProductName();
        productsPage.addFirstProductToCart();
        
        // Wait for modal
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Go to cart
        CartPage cartPage = productsPage.clickViewCart();
        
        // Get cart details
        String cartProductName = cartPage.getProductName();
        String cartPrice = cartPage.getProductPrice();
        String cartQuantity = cartPage.getProductQuantity();
        
        System.out.println("Cart Details:");
        System.out.println("  - Name: " + cartProductName);
        System.out.println("  - Price: " + cartPrice);
        System.out.println("  - Quantity: " + cartQuantity);
        
        // Proceed to checkout
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        
        // Wait for checkout page to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Verify checkout page displays correctly
        Assert.assertTrue(checkoutPage.isDeliveryAddressDisplayed(), 
                "Delivery address is not displayed on checkout page");
        
        // Verify product details on checkout page
        String checkoutProductName = checkoutPage.getProductName();
        String checkoutPrice = checkoutPage.getProductPrice();
        String checkoutQuantity = checkoutPage.getProductQuantity();
        
        System.out.println("Checkout Page Details:");
        System.out.println("  - Name: " + checkoutProductName);
        System.out.println("  - Price: " + checkoutPrice);
        System.out.println("  - Quantity: " + checkoutQuantity);
        
        // Verify details match
        Assert.assertTrue(checkoutProductName.contains(cartProductName) || 
                         cartProductName.contains(checkoutProductName),
                "Product name on checkout page does not match cart");
        
        Assert.assertEquals(checkoutPrice.trim(), cartPrice.trim(),
                "Product price on checkout page does not match cart");
        
        Assert.assertTrue(checkoutQuantity.contains("1") || cartQuantity.contains("1"),
                "Product quantity is incorrect");
        
        System.out.println("✓ Checkout Test Passed: Product details verified successfully on checkout page");
    }
}
