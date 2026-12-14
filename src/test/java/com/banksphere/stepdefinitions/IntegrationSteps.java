
package com.banksphere.stepdefinitions;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.banksphere.api.config.ApiConfigReader;
import com.banksphere.api.context.ScenarioContext;
import com.banksphere.config.ConfigReader;
import com.banksphere.driver.DriverFactory;
import com.banksphere.pages.AccountOverviewPage;
import com.banksphere.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class IntegrationSteps {

    private LoginPage loginPage;
    private AccountOverviewPage accountOverviewPage;

    private static final Logger logger = LogManager.getLogger(IntegrationSteps.class);

    private WebDriver driver;

    // -----------------------------------------
    // FLOW 1: API TO UI
    // -----------------------------------------

    @Given("customer account details are retrieved through ParaBank API")
    public void retrieveCustomerAccountDetailsThroughAPI() {

        String username =
                ConfigReader.getProperty("testUsername");

        String password =
                ConfigReader.getProperty("testPassword");

        // Step 1: Customer login through API

        String loginEndpoint =
                ApiConfigReader.getProperty("PARA_001.endpoint");

        String baseUrl =
                ApiConfigReader.getProperty("PARA_001.baseUrl");

        Response loginResponse =
                RestAssured.given()
                        .baseUri(baseUrl)
                        .accept(ContentType.JSON)
                        .pathParam("username", username)
                        .pathParam("password", password)
                        .when()
                        .get(loginEndpoint);

        logger.info(
                "API login response status: {}",
                loginResponse.getStatusCode()
        );

        logger.info(
                "API login response time: {} ms",
                loginResponse.getTime()
        );



        Assert.assertEquals(
                loginResponse.getStatusCode(),
                200,
                "API login failed"
        );

        int customerId =
                loginResponse.jsonPath().getInt("id");

        Assert.assertTrue(
                customerId > 0,
                "Invalid customer ID returned by API"
        );

        ScenarioContext.setValue(
                "customerId",
                customerId
        );

        // Step 2: Retrieve customer accounts

        String accountsEndpoint =
                ApiConfigReader.getProperty("PARA_002.endpoint");

        Response accountsResponse =
                RestAssured.given()
                        .baseUri(baseUrl)
                        .accept(ContentType.JSON)
                        .pathParam("customerId", customerId)
                        .when()
                        .get(accountsEndpoint);

        logger.info(
                "Accounts API status: {}",
                accountsResponse.getStatusCode()
        );

        logger.info(
                "Accounts API response time: {} ms",
                accountsResponse.getTime()
        );

        Assert.assertEquals(
                accountsResponse.getStatusCode(),
                200,
                "Unable to retrieve customer accounts"
        );

        List<Map<String, Object>> accounts =
                accountsResponse.jsonPath().getList("$");

        Assert.assertNotNull(
                accounts,
                "Account response is null"
        );

        Assert.assertFalse(
                accounts.isEmpty(),
                "No customer accounts found"
        );

        // Step 3: Store first account details

        Object accountId =
                accounts.get(0).get("id");

        Object balance =
                accounts.get(0).get("balance");

        Assert.assertNotNull(accountId);
        Assert.assertNotNull(balance);

        ScenarioContext.setValue(
                "apiAccountId",
                accountId
        );

        ScenarioContext.setValue(
                "apiBalance",
                balance
        );

        System.out.println(
                "API Account ID: " + accountId
        );

        System.out.println(
                "API Account Balance: " + balance
        );
    }


    @When("customer logs into ParaBank through UI")
    public void customerLogsIntoParaBankThroughUI() {

        driver = DriverFactory.getDriver();

        driver.get(
                ConfigReader.getProperty("baseUrl")
        );

        loginPage = new LoginPage(driver);

        loginPage.enterUsername(
                ConfigReader.getProperty("testUsername")
        );

        loginPage.enterPassword(
                ConfigReader.getProperty("testPassword")
        );

        loginPage.clickLogin();

        Assert.assertTrue(
                loginPage.isAccountsOverviewDisplayed(),
                "Unable to login through UI"
        );
    }


    @Then("UI account details should match API response")
    public void uiAccountDetailsShouldMatchAPIResponse() {

        accountOverviewPage =
                new AccountOverviewPage(driver);

        String uiAccountId =
                accountOverviewPage.getFirstAccountNumber();

        String uiBalance =
                accountOverviewPage.getFirstAccountBalance();

        String apiAccountId =
                String.valueOf(
                        ScenarioContext.getValue("apiAccountId")
                );

        Object apiBalance =
                ScenarioContext.getValue("apiBalance");

        Assert.assertEquals(
                uiAccountId,
                apiAccountId,
                "UI account number does not match API account ID"
        );

        Assert.assertEquals(
                normalizeAmount(uiBalance),
                normalizeAmount(apiBalance),
                "UI account balance does not match API balance"
        );

        System.out.println(
                "UI and API account details matched successfully"
        );
    }


    // -----------------------------------------
    // FLOW 2: UI TO API
    // -----------------------------------------

//    @Given("customer logs into ParaBank through UI")
//    public void customerLogsIntoParaBankThroughUIForAccountValidation() {
//
//        customerLogsIntoParaBankThroughUI();
//    }


    @When("customer account details are retrieved through UI")
    public void retrieveAccountDetailsThroughUI() {

        accountOverviewPage =
                new AccountOverviewPage(DriverFactory.getDriver());

        Assert.assertTrue(
                accountOverviewPage.isAccountOverviewDisplayed(),
                "Account overview is not displayed"
        );

        String accountId =
                accountOverviewPage.getFirstAccountNumber();

        String balance =
                accountOverviewPage.getFirstAccountBalance();

        ScenarioContext.setValue(
                "uiAccountId",
                accountId
        );

        ScenarioContext.setValue(
                "uiBalance",
                balance
        );
    }


    @And("corresponding account details are retrieved through API")
    public void retrieveCorrespondingAccountDetailsThroughAPI() {

        String baseUrl =
                ApiConfigReader.getProperty("PARA_003.baseUrl");

        String endpoint =
                ApiConfigReader.getProperty("PARA_003.endpoint");

        String accountId =
                String.valueOf(
                        ScenarioContext.getValue("uiAccountId")
                );

        Response response =
                RestAssured.given()
                        .baseUri(baseUrl)
                        .accept(ContentType.JSON)
                        .pathParam("accountId", accountId)
                        .when()
                        .get(endpoint);

        logger.info(
                "Account details API status: {}",
                response.getStatusCode()
        );

        logger.info(
                "Account details API response time: {} ms",
                response.getTime()
        );

        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Unable to retrieve account details through API"
        );

        Object apiAccountId =
                response.jsonPath().get("id");

        Object apiBalance =
                response.jsonPath().get("balance");

        Assert.assertNotNull(apiAccountId);
        Assert.assertNotNull(apiBalance);

        ScenarioContext.setValue(
                "apiAccountId",
                apiAccountId
        );

        ScenarioContext.setValue(
                "apiBalance",
                apiBalance
        );
    }


    @Then("UI and API account information should be identical")
    public void uiAndAPIAccountInformationShouldBeIdentical() {

        String uiAccountId =
                String.valueOf(
                        ScenarioContext.getValue("uiAccountId")
                );

        String uiBalance =
                String.valueOf(
                        ScenarioContext.getValue("uiBalance")
                );

        String apiAccountId =
                String.valueOf(
                        ScenarioContext.getValue("apiAccountId")
                );

        Object apiBalance =
                ScenarioContext.getValue("apiBalance");

        Assert.assertEquals(
                uiAccountId,
                apiAccountId,
                "Account IDs do not match"
        );

        Assert.assertEquals(
                normalizeAmount(uiBalance),
                normalizeAmount(apiBalance),
                "Account balances do not match"
        );

        System.out.println(
                "UI to API account validation successful"
        );
    }


    // -----------------------------------------
    // COMMON AMOUNT NORMALIZATION
    // -----------------------------------------

    private BigDecimal normalizeAmount(Object amount) {

        String value =
                String.valueOf(amount)
                        .replace("$", "")
                        .replace(",", "")
                        .trim();

        return new BigDecimal(value)
                .setScale(2, RoundingMode.HALF_UP);
    }
}
