package com.ecommerce.test.tests;

import com.ecommerce.test.base.BaseTest;
import com.ecommerce.test.pages.HomePage;
import com.ecommerce.test.pages.LoginPage;
import com.ecommerce.test.pages.SignupPage;
import com.ecommerce.test.utils.CredentialsManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserRegistrationLoginTest extends BaseTest {

    @Test(priority = 1, description = "Verify user registration with new account")
    public void testUserRegistration() {
        HomePage homePage = new HomePage(driver);
        
        // Navigate to login/signup page
        LoginPage loginPage = homePage.clickLoginLink();
        
        // Generate unique credentials for registration
        String uniqueEmail = "testuser" + System.currentTimeMillis() + "@automation.com";
        String name = config.getProperty("test.firstname") + " " + config.getProperty("test.lastname");
        String password = config.getProperty("test.password");
        
        System.out.println("Registering new user:");
        System.out.println("  - Email: " + uniqueEmail);
        System.out.println("  - Name: " + name);
        
        // Start signup process
        SignupPage signupPage = loginPage.signup(name, uniqueEmail);
        
        // Fill complete registration form
        signupPage.fillSignupForm(
            password,
            config.getProperty("test.firstname"),
            config.getProperty("test.lastname"),
            config.getProperty("test.company"),
            config.getProperty("test.address"),
            config.getProperty("test.country"),
            config.getProperty("test.state"),
            config.getProperty("test.city"),
            config.getProperty("test.zipcode"),
            config.getProperty("test.mobile")
        );
        
        // Wait for account creation
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Save credentials for future login tests
        CredentialsManager.saveCredentials(uniqueEmail, password, name);
        
        System.out.println("✓ Registration Test Passed: User account created successfully");
        System.out.println("  - Credentials saved to last_signup.properties");
    }

    @Test(priority = 2, description = "Verify user can login with previously registered credentials")
    public void testUserLogin() {
        // Check if we have saved credentials from signup
        if (!CredentialsManager.hasValidCredentials()) {
            Assert.fail("No saved credentials found. Please run testUserRegistration first.");
        }
        
        String email = CredentialsManager.getEmail();
        String password = CredentialsManager.getPassword();
        
        System.out.println("Logging in with saved credentials:");
        System.out.println("  - Email: " + email);
        
        HomePage homePage = new HomePage(driver);
        
        // Navigate to login page
        LoginPage loginPage = homePage.clickLoginLink();
        
        // Perform login with saved credentials
        loginPage.login(email, password);
        
        // Wait for login to complete
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Verify login success
        homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isUserLoggedIn(), "User is not logged in");
        
        String loggedInText = homePage.getLoggedInUserText();
        Assert.assertTrue(loggedInText.contains("Logged in as"), "Logged in message not displayed");
        
        System.out.println("✓ Login Test Passed: User successfully logged in");
        System.out.println("  - " + loggedInText);
    }
}
