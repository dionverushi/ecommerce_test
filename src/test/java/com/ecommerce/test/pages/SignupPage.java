package com.ecommerce.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class SignupPage extends BasePage {
    // Account Information Locators
    private By titleMr = By.id("id_gender1");
    private By password = By.id("password");
    private By dayOfBirth = By.id("days");
    private By monthOfBirth = By.id("months");
    private By yearOfBirth = By.id("years");
    private By newsletter = By.id("newsletter");
    private By specialOffers = By.id("optin");

    // Address Information Locators
    private By firstName = By.id("first_name");
    private By lastName = By.id("last_name");
    private By company = By.id("company");
    private By address1 = By.id("address1");
    private By country = By.id("country");
    private By state = By.id("state");
    private By city = By.id("city");
    private By zipcode = By.id("zipcode");
    private By mobileNumber = By.id("mobile_number");
    private By createAccountButton = By.xpath("//button[@data-qa='create-account']");

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    public void fillSignupForm(String pwd, String firstName, String lastName, 
                               String company, String address, String country,
                               String state, String city, String zipcode, String mobile) {
        clickElement(titleMr);
        typeText(password, pwd);
        
        new Select(driver.findElement(dayOfBirth)).selectByValue("1");
        new Select(driver.findElement(monthOfBirth)).selectByValue("1");
        new Select(driver.findElement(yearOfBirth)).selectByValue("1990");
        
        clickElement(newsletter);
        clickElement(specialOffers);
        
        typeText(this.firstName, firstName);
        typeText(this.lastName, lastName);
        typeText(this.company, company);
        typeText(this.address1, address);
        
        new Select(driver.findElement(this.country)).selectByVisibleText(country);
        
        typeText(this.state, state);
        typeText(this.city, city);
        typeText(this.zipcode, zipcode);
        typeText(this.mobileNumber, mobile);
        
        clickElement(createAccountButton);
        handleGoogleVignetteAd();
    }
}
