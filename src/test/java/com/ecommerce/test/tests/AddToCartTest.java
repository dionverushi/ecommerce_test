package com.ecommerce.test.tests;

import com.ecommerce.test.base.BaseTest;
import com.ecommerce.test.pages.CartPage;
import com.ecommerce.test.pages.HomePage;
import com.ecommerce.test.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {

    @Test(description = "Verify product can be added to cart")
    public void testAddProductToCart() {
        HomePage homePage = new HomePage(driver);
        
        // Navigate to products page
        ProductsPage productsPage = homePage.clickProductsLink();
        
        // Get product name before adding to cart
        String productName = productsPage.getFirstProductName();
        System.out.println("Selected Product: " + productName);
        
        // Add first product to cart
        productsPage.addFirstProductToCart();
        
        // Wait for modal to appear
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Click view cart
        CartPage cartPage = productsPage.clickViewCart();
        
        // Verify product is in cart
        Assert.assertTrue(cartPage.isProductInCart(), "Product is not in the cart");
        
        String cartProductName = cartPage.getProductName();
        Assert.assertTrue(cartProductName.contains(productName) || productName.contains(cartProductName),
                "Product name in cart does not match selected product");
        
        // Verify cart details are displayed
        Assert.assertFalse(cartPage.getProductPrice().isEmpty(), "Product price is not displayed");
        Assert.assertFalse(cartPage.getProductQuantity().isEmpty(), "Product quantity is not displayed");
        
        System.out.println("✓ Add to Cart Test Passed: Product successfully added to cart");
        System.out.println("  - Product Name: " + cartProductName);
        System.out.println("  - Product Price: " + cartPage.getProductPrice());
        System.out.println("  - Product Quantity: " + cartPage.getProductQuantity());
    }
}
