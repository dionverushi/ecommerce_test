package com.ecommerce.test.tests;

import com.ecommerce.test.base.BaseTest;
import com.ecommerce.test.pages.HomePage;
import com.ecommerce.test.pages.LoginPage;
import com.ecommerce.test.utils.CredentialsManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {

    @Test(description = "Verify user can logout successfully")
    public void testUserLogout() {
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
        
        // Verify user is logged in
        homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isUserLoggedIn(), "User is not logged in before logout");
        
        System.out.println("User logged in successfully");
        
        // Perform logout
        homePage.clickLogoutLink();
        
        // Wait for logout to complete
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Verify user is logged out
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"), 
                "User was not redirected to login page after logout");
        
        System.out.println("✓ Logout Test Passed: User successfully logged out");
        System.out.println("  - Current URL: " + driver.getCurrentUrl());
        System.out.println("  - Login page is accessible");
    }
}
