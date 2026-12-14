
package com.banksphere.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.banksphere.config.ConfigReader;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators

    private By usernameField =
            By.name("username");

    private By passwordField =
            By.name("password");

    private By loginButton =
            By.cssSelector("input[value='Log In']");

    private By errorMessage =
            By.cssSelector("#rightPanel .error");

    private By accountsOverviewHeading =
            By.xpath("//h1[normalize-space()='Accounts Overview']");

    // Constructor

    public LoginPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(ConfigReader.getIntProperty("explicitWait"))
        );
    }

    // Enter Username

    public void enterUsername(String username) {

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        usernameField
                )
        );

        element.clear();
        element.sendKeys(username);
    }

    // Enter Password

    public void enterPassword(String password) {

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        passwordField
                )
        );

        element.clear();
        element.sendKeys(password);
    }

    // Click Login Button

    public void clickLogin() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        loginButton
                )
        ).click();
    }

    // Get Login Error Message

    public String getLoginErrorMessage() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        errorMessage
                )
        ).getText();
    }

    // Verify Successful Login

    public boolean isAccountsOverviewDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        accountsOverviewHeading
                )
        ).isDisplayed();
    }
}
