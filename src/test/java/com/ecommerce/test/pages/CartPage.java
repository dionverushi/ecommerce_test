package com.ecommerce.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
    // Locators
    private By productInCart = By.xpath("//tr[@id='product-1']");
    private By productName = By.xpath("//tr[@id='product-1']//h4/a");
    private By productPrice = By.xpath("//tr[@id='product-1']//td[@class='cart_price']");
    private By productQuantity = By.xpath("//tr[@id='product-1']//td[@class='cart_quantity']");
    private By proceedToCheckoutButton = By.xpath("//a[contains(text(),'Proceed To Checkout')]");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductInCart() {
        return isElementDisplayed(productInCart);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public String getProductQuantity() {
        return getText(productQuantity);
    }

    public CheckoutPage proceedToCheckout() {
        handleGoogleVignetteAd();
        clickElement(proceedToCheckoutButton);
        return new CheckoutPage(driver);
    }
}
