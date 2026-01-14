package com.ecommerce.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {
    // Locators
    private By deliveryAddress = By.xpath("//ul[@id='address_delivery']");
    private By productName = By.xpath("//tr[@id='product-1']//h4/a");
    private By productPrice = By.xpath("//tr[@id='product-1']//td[@class='cart_price']");
    private By productQuantity = By.xpath("//tr[@id='product-1']//td[@class='cart_quantity']");
    private By totalPrice = By.xpath("//tr[@id='product-1']//td[@class='cart_total']");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDeliveryAddressDisplayed() {
        return isElementDisplayed(deliveryAddress);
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

    public String getTotalPrice() {
        return getText(totalPrice);
    }

    public boolean verifyProductDetails(String expectedName, String expectedPrice, String expectedQuantity) {
        String actualName = getProductName();
        String actualPrice = getProductPrice();
        String actualQuantity = getProductQuantity();
        
        return actualName.contains(expectedName) && 
               actualPrice.contains(expectedPrice) && 
               actualQuantity.contains(expectedQuantity);
    }
}
