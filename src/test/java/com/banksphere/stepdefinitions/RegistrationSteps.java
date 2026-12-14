package com.banksphere.stepdefinitions;

import com.banksphere.config.ConfigReader;
import com.banksphere.pages.RegistrationPage;
import com.banksphere.driver.DriverFactory;

import com.github.javafaker.Faker;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import java.util.UUID;

public class RegistrationSteps {

    private RegistrationPage registrationPage;
    private Faker faker = new Faker();

    private String username;

    private String password;

    public RegistrationSteps() {
//        registrationPage =
//                new RegistrationPage(DriverFactory.getDriver());
    }

    @Given("user is on ParaBank registration page")
    public void userIsOnRegistrationPage() {

        WebDriver driver = DriverFactory.getDriver();

        String url = ConfigReader.getProperty("baseUrl");

        System.out.println("Configured URL: " + url);

        driver.get(url);

        System.out.println("Actual URL: " + driver.getCurrentUrl());

        System.out.println("Page Title: " + driver.getTitle());

        registrationPage = new RegistrationPage(driver);

        // Click Register link
        registrationPage.clickRegister();

        System.out.println("Registration page opened successfully");
    }

    @When("user registers with valid customer details")
    public void user_registers_with_valid_details() {

        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();

        String address = faker.address().streetAddress();
        String city = faker.address().city();
        String state = faker.address().state();
        String zip = faker.address().zipCode();

        String phone = "9876543210";
        String ssn = faker.idNumber().ssnValid();

        username = "bs_" + UUID.randomUUID().toString().replace("-", "");


        password = "Bank@12345";

        registrationPage.enterCustomerDetails(
                firstName,
                lastName,
                address,
                city,
                state,
                zip,
                phone,
                ssn,
                username,
                password,
                password
        );

        registrationPage.clickRegisterButton();
    }

    @Then("registration should be successful")
    public void registration_should_be_successful() {

        Assert.assertTrue(
                registrationPage.isRegistrationSuccessful(),
                "Customer registration failed!"
        );

        System.out.println(
                "Registration successful. Username: " + username);
    }

    @When("user submits registration without first name")
    public void submit_without_first_name() {

        registrationPage.enterCustomerDetails(
                "",
                faker.name().lastName(),
                faker.address().streetAddress(),
                faker.address().city(),
                faker.address().state(),
                faker.address().zipCode(),
                "9876543210",
                faker.idNumber().ssnValid(),
                "user" + System.currentTimeMillis(),
                "Bank@12345",
                "Bank@12345"
        );

        registrationPage.clickRegisterButton();
    }

    @Then("first name validation error should be displayed")
    public void validate_first_name_error() {

        Assert.assertTrue(
                registrationPage.isFirstNameErrorDisplayed(),
                "First name validation error not displayed!"
        );
    }

    @When("user submits registration with mismatched passwords")
    public void submit_with_mismatched_passwords() {

        registrationPage.enterCustomerDetails(
                faker.name().firstName(),
                faker.name().lastName(),
                faker.address().streetAddress(),
                faker.address().city(),
                faker.address().state(),
                faker.address().zipCode(),
                "9876543210",
                faker.idNumber().ssnValid(),
                "user" + System.currentTimeMillis(),
                "Bank@12345",
                "Wrong@12345"
        );

        registrationPage.clickRegisterButton();
    }

    @Then("password mismatch validation error should be displayed")
    public void validate_password_error() {

        Assert.assertTrue(
                registrationPage.isPasswordErrorDisplayed(),
                "Password mismatch error not displayed!"
        );
    }
}