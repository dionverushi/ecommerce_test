package com.ecommerce.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {
    // Locators
    private By firstProductAddToCart = By.xpath("(//div[@class='productinfo text-center']//a[contains(@class,'add-to-cart')])[1]");
    private By continueShoppingButton = By.xpath("//button[contains(text(),'Continue Shopping')]");
    private By viewCartLink = By.xpath("//u[text()='View Cart']");
    private By productName = By.xpath("(//div[@class='productinfo text-center']//p)[1]");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String getFirstProductName() {
        return getText(productName);
    }

    public void addFirstProductToCart() {
        handleGoogleVignetteAd();
        clickElement(firstProductAddToCart);
    }

    public void clickContinueShopping() {
        clickElement(continueShoppingButton);
    }

    public CartPage clickViewCart() {
        clickElement(viewCartLink);
        return new CartPage(driver);
    }
}
