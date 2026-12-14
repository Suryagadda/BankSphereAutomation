package com.banksphere.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));
    }

    // Registration link
    private By registerLink =
            By.linkText("Register");

    // Registration form fields
    private By firstName =
            By.name("customer.firstName");

    private By lastName =
            By.name("customer.lastName");

    private By address =
            By.name("customer.address.street");

    private By city =
            By.name("customer.address.city");

    private By state =
            By.name("customer.address.state");

    private By zipCode =
            By.name("customer.address.zipCode");

    private By phone =
            By.name("customer.phoneNumber");

    private By ssn =
            By.name("customer.ssn");

    private By username =
            By.name("customer.username");

    private By password =
            By.name("customer.password");

    private By confirmPassword =
            By.name("repeatedPassword");

    private By registerButton =
            By.xpath("//input[@value='Register']");

    private By successMessage =
            By.xpath("//*[contains(text(),'created successfully')]");

    private By firstNameError =
            By.id("customer.firstName.errors");

    private By passwordError =
            By.id("repeatedPassword.errors");

    // Open Registration page
    // Open Registration page
    public void clickRegister() {

        wait.until(ExpectedConditions
                .elementToBeClickable(registerLink)).click();

        // Wait until registration form loads
        wait.until(ExpectedConditions
                .visibilityOfElementLocated(firstName));

        System.out.println("Registration page opened successfully");
    }
    // Enter customer details
    public void enterCustomerDetails(
            String fname,
            String lname,
            String addr,
            String cityName,
            String stateName,
            String zip,
            String phoneNumber,
            String socialSecurity,
            String user,
            String pass,
            String confirmPass) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName))
                .sendKeys(fname);

        driver.findElement(lastName).sendKeys(lname);
        driver.findElement(address).sendKeys(addr);
        driver.findElement(city).sendKeys(cityName);
        driver.findElement(state).sendKeys(stateName);
        driver.findElement(zipCode).sendKeys(zip);
        driver.findElement(phone).sendKeys(phoneNumber);
        driver.findElement(ssn).sendKeys(socialSecurity);
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(confirmPassword).sendKeys(confirmPass);

        System.out.println("Customer details entered successfully");
    }

    // Click Registration button
    public void clickRegisterButton() {
        wait.until(ExpectedConditions
                .elementToBeClickable(registerButton)).click();
    }

    // Validate registration success
    public boolean isRegistrationSuccessful() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(successMessage))
                .isDisplayed();
    }

    // Validate first name error
    public boolean isFirstNameErrorDisplayed() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(firstNameError))
                .isDisplayed();
    }

    // Validate password mismatch error
    public boolean isPasswordErrorDisplayed() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(passwordError))
                .isDisplayed();
    }
}