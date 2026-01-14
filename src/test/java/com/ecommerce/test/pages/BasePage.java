package com.ecommerce.test.pages;

import com.ecommerce.test.utils.WaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
    protected WebDriver driver;
    protected WaitHelper waitHelper;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver, 20);
        PageFactory.initElements(driver, this);
        handleGoogleVignetteAd();
    }

    protected void handleGoogleVignetteAd() {
        try {
            if (driver.getCurrentUrl().contains("#google_vignette")) {
                driver.navigate().back();
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            // Ad not present, continue
        }
    }

    protected void clickElement(By locator) {
        WebElement element = waitHelper.waitForElementClickable(locator);
        element.click();
    }

    protected void typeText(By locator, String text) {
        WebElement element = waitHelper.waitForElementVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitHelper.waitForElementVisible(locator).getText();
    }

    protected boolean isElementDisplayed(By locator) {
        try {
            return waitHelper.waitForElementVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }
}
