
package com.banksphere.stepdefinitions;

import com.banksphere.config.ConfigReader;
import com.banksphere.driver.DriverFactory;
import com.banksphere.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginSteps {

    private LoginPage loginPage;


    @Given("user is on the banking login page")
    public void userIsOnLoginPage() {

        // Get browser driver
        WebDriver driver = DriverFactory.getDriver();

        // Read application URL
        String url = ConfigReader.getProperty("baseUrl");

        // Open banking application
        driver.get(url);

        // Initialize Login Page
        loginPage = new LoginPage(driver);

        System.out.println("Current URL: " + driver.getCurrentUrl());

        System.out.println("Page Title: " + driver.getTitle());

        System.out.println("User is on banking login page");
    }


    @When("user logs in with valid credentials")
    public void userLogsInWithValidCredentials() {

        String username =
                ConfigReader.getProperty("testUsername");

        String password =
                ConfigReader.getProperty("testPassword");

        loginPage.enterUsername(username);

        loginPage.enterPassword(password);

        loginPage.clickLogin();
    }

    @When("user logs in with username {string} and password {string}")
    public void userLogsInWithCredentials(
            String username,
            String password) {

        loginPage.enterUsername(username);

        loginPage.enterPassword(password);

        loginPage.clickLogin();
    }

    @Then("user should see the accounts overview")
    public void userShouldSeeAccountsOverview() {

        Assert.assertTrue(
                loginPage.isAccountsOverviewDisplayed(),
                "Accounts Overview page was not displayed"
        );

        System.out.println(
                "Login successful"
        );
    }

    @Then("user should see the login error message")
    public void userShouldSeeLoginErrorMessage() {

        String actualMessage =
                loginPage.getLoginErrorMessage();

        System.out.println(
                "Login Error: " + actualMessage
        );

        Assert.assertTrue(
                actualMessage.toLowerCase().contains(
                        "could not be verified"
                ),
                "Expected login error message was not displayed"
        );
    }
}
