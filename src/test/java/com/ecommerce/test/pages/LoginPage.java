package com.ecommerce.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    // Login Locators
    private By loginEmail = By.xpath("//input[@data-qa='login-email']");
    private By loginPassword = By.xpath("//input[@data-qa='login-password']");
    private By loginButton = By.xpath("//button[@data-qa='login-button']");

    // Signup Locators
    private By signupName = By.xpath("//input[@data-qa='signup-name']");
    private By signupEmail = By.xpath("//input[@data-qa='signup-email']");
    private By signupButton = By.xpath("//button[@data-qa='signup-button']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String email, String password) {
        typeText(loginEmail, email);
        typeText(loginPassword, password);
        clickElement(loginButton);
        handleGoogleVignetteAd();
    }

    public SignupPage signup(String name, String email) {
        typeText(signupName, name);
        typeText(signupEmail, email);
        clickElement(signupButton);
        return new SignupPage(driver);
    }
}
