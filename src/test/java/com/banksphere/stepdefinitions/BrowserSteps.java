
package com.banksphere.stepdefinitions;

import com.banksphere.config.ConfigReader;
import com.banksphere.driver.DriverFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class BrowserSteps {

    WebDriver driver;

    @Given("user launches the banking application")
    public void launchBankingApplication() {

        driver = DriverFactory.getDriver();

        String url =
                ConfigReader.getProperty("baseUrl");

        driver.get(url);

        System.out.println(
                "Banking application opened"
        );
    }

    @When("user verifies the application title")
    public void verifyApplicationTitle() {

        String actualTitle = driver.getTitle();

        System.out.println(
                "Application Title: " + actualTitle
        );

        Assert.assertTrue(
                actualTitle.toLowerCase().contains("para"),
                "Application title is incorrect"
        );
    }

    @Then("banking application should be displayed")
    public void verifyBankingApplication() {

        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(
                currentUrl.contains("parabank"),
                "Banking application URL is incorrect"
        );

        System.out.println(
                "Banking application verified successfully"
        );
    }
}
