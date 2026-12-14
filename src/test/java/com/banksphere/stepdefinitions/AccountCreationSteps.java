
package com.banksphere.stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.banksphere.config.ConfigReader;
import com.banksphere.driver.DriverFactory;
import com.banksphere.pages.LoginPage;
import com.banksphere.pages.AccountCreationPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class AccountCreationSteps {

    private LoginPage loginPage;
    private AccountCreationPage accountPage;

    // Login using existing LoginPage
    @Given("customer is logged into ParaBank")
    public void customerIsLoggedIntoParaBank() {

        WebDriver driver = DriverFactory.getDriver();

        driver.get(
                ConfigReader.getProperty("baseUrl")
        );

        // Reuse existing LoginPage
        loginPage = new LoginPage(driver);

        String username =
                ConfigReader.getProperty("testUsername");

        String password =
                ConfigReader.getProperty("testPassword");

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        Assert.assertTrue(
                loginPage.isAccountsOverviewDisplayed(),
                "Login failed. Accounts Overview was not displayed."
        );

        // Initialize Account Creation Page
        accountPage = new AccountCreationPage(driver);

        System.out.println("Customer logged in successfully");
    }

    // Open New Account page
    @When("customer opens new account")
    public void customerOpensNewAccount() {

        accountPage.clickOpenNewAccount();

        System.out.println("Open New Account page displayed");
    }

    // Select account type
    @When("customer selects {string} account type")
    public void customerSelectsAccountType(String accountType) {

        accountPage.selectAccountType(accountType);

        System.out.println(
                "Selected account type: " + accountType
        );
    }

    // Select funding account
    @When("customer selects an existing funding account")
    public void customerSelectsFundingAccount() {

        accountPage.selectFundingAccount();

        System.out.println("Funding account selected");
    }

    // Submit account creation request
    @When("customer submits new account request")
    public void customerSubmitsNewAccountRequest() {

        accountPage.clickOpenAccountButton();

        System.out.println("New account request submitted");
    }

    // Verify account creation
    @Then("new account should be created successfully")
    public void newAccountShouldBeCreatedSuccessfully() {

        Assert.assertTrue(
                accountPage.isAccountCreated(),
                "New account creation was unsuccessful"
        );

        String accountNumber =
                accountPage.getNewAccountNumber();

        System.out.println(
                "New Account Number: " + accountNumber
        );

        Assert.assertFalse(
                accountNumber.trim().isEmpty(),
                "New account number is empty"
        );
    }
}
