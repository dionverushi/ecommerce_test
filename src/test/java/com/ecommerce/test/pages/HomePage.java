package com.ecommerce.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    // Locators
    private By loginLink = By.xpath("//a[@href='/login']");
    private By logoutLink = By.xpath("//a[@href='/logout']");
    private By productsLink = By.xpath("//a[@href='/products']");
    private By cartLink = By.xpath("//a[@href='/view_cart']");
    private By loggedInUser = By.xpath("//a[contains(text(),'Logged in as')]");
    private By signupLoginText = By.xpath("//a[contains(text(),'Signup')]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public LoginPage clickLoginLink() {
        handleGoogleVignetteAd();
        clickElement(loginLink);
        return new LoginPage(driver);
    }

    public ProductsPage clickProductsLink() {
        handleGoogleVignetteAd();
        clickElement(productsLink);
        return new ProductsPage(driver);
    }

    public CartPage clickCartLink() {
        handleGoogleVignetteAd();
        clickElement(cartLink);
        return new CartPage(driver);
    }

    public void clickLogoutLink() {
        handleGoogleVignetteAd();
        clickElement(logoutLink);
    }

    public boolean isUserLoggedIn() {
        return isElementDisplayed(loggedInUser);
    }

    public boolean isLoginLinkVisible() {
        return isElementDisplayed(signupLoginText);
    }

    public String getLoggedInUserText() {
        return getText(loggedInUser);
    }
}
