package com.banksphere.stepdefinitions;

import com.banksphere.api.config.ApiConfigReader;
import com.banksphere.api.context.ScenarioContext;
import com.banksphere.api.utils.ApiUtils;
import com.banksphere.config.ConfigReader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.http.ContentType;

import org.testng.Assert;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GenericApiSteps {

    private static final Logger logger =
            LogManager.getLogger(GenericApiSteps.class);

    private String baseUrl;
    private String endpoint;
    private String requestBody;

    private Response response;

    private final Map<String, String> pathParameters =
            new HashMap<>();

    private final Map<String, String> queryParameters =
            new HashMap<>();


    // STEP 1: Select API endpoint

    @Given("API endpoint is {string}")
    public void apiEndpointIs(String endpointId) {

        baseUrl = ApiConfigReader.getProperty(
                endpointId + ".baseUrl");

        endpoint = ApiConfigReader.getProperty(
                endpointId + ".endpoint");

        pathParameters.clear();
        queryParameters.clear();

        requestBody = null;

        logger.info("Base URL: {}", baseUrl);
        logger.info("Endpoint: {}", endpoint);
    }


    // STEP 2: Read path parameter from config.properties

    @And("path parameter {string} is read from config {string}")
    public void pathParameterIsReadFromConfig(
            String parameterName,
            String configKey) {

        String value = ConfigReader.getProperty(configKey);

        pathParameters.put(parameterName, value);
    }


    // STEP 3: Read path parameter from ScenarioContext

    @And("path parameter {string} is stored value {string}")
    public void pathParameterIsStoredValue(
            String parameterName,
            String variableName) {

        Object value = ScenarioContext.getValue(variableName);

        pathParameters.put(
                parameterName,
                String.valueOf(value));
    }


    // STEP 4: Set a direct query parameter

    @And("query parameter {string} is {string}")
    public void queryParameterIs(
            String parameterName,
            String value) {

        queryParameters.put(parameterName, value);
    }


    // STEP 5: Set a query parameter from ScenarioContext

    @And("query parameter {string} is stored value {string}")
    public void queryParameterIsStoredValue(
            String parameterName,
            String variableName) {

        Object value = ScenarioContext.getValue(variableName);

        queryParameters.put(
                parameterName,
                String.valueOf(value));
    }

    @And("path parameter {string} is {string}")
    public void pathParameterIs(
            String parameterName,
            String value) {

        pathParameters.put(parameterName, value);
    }

    // STEP 6: Execute API without JSON payload

    @When("the {string} service is called")
    public void serviceIsCalled(String method) {

        executeRequest(method);
    }


    // STEP 7: Execute API with external JSON payload

    @When("the {string} service is called with JSON payload {string}")
    public void serviceIsCalledWithJsonPayload(
            String method,
            String jsonFileName) {

        requestBody = ApiUtils.readJsonFile(jsonFileName);

        executeRequest(method);
    }


    // COMMON API EXECUTION METHOD

    private void executeRequest(String method) {

        RequestSpecification request =
                RestAssured.given()
                        .baseUri(baseUrl)
                        .accept(ContentType.JSON)
                        .contentType(ContentType.JSON);

        // Add path parameters

        for (Map.Entry<String, String> entry :
                pathParameters.entrySet()) {

            request.pathParam(
                    entry.getKey(),
                    entry.getValue());
        }

        // Add query parameters

        for (Map.Entry<String, String> entry :
                queryParameters.entrySet()) {

            request.queryParam(
                    entry.getKey(),
                    entry.getValue());
        }

        // Add JSON request body when available

        if (requestBody != null) {

            request.body(requestBody);
        }

        // Execute based on HTTP method

        switch (method.toUpperCase()) {

            case "GET":

                response = request.get(endpoint);
                break;

            case "POST":

                response = request.post(endpoint);
                break;

            case "PUT":

                response = request.put(endpoint);
                break;

            case "DELETE":

                response = request.delete(endpoint);
                break;

            case "PATCH":

                response = request.patch(endpoint);
                break;

            default:

                throw new IllegalArgumentException(
                        "Unsupported HTTP method: " + method);
        }

        logger.info("HTTP Method: {}", method);

        logger.info(
                "Executing API endpoint: {}",
                endpoint
        );

        logger.info(
                "API response status: {}",
                response.getStatusCode()
        );

        logger.info(
                "API response time: {} ms",
                response.getTime()
        );

        if (response.getStatusCode() >= 400) {

            logger.error(
                    "API request failed. Status: {}, Endpoint: {}",
                    response.getStatusCode(),
                    endpoint
            );
        }
        }


    // STEP 8: Validate response status code

    @Then("the response code should be {int}")
    public void responseCodeShouldBe(int expectedStatusCode) {

        Assert.assertEquals(
                response.getStatusCode(),
                expectedStatusCode,
                "Unexpected API response status code");
    }


    // STEP 9: Validate response attribute is not null

    @And("the response attribute {string} should not be null")
    public void responseAttributeShouldNotBeNull(
            String attributePath) {

        Object actualValue =
                response.jsonPath().get(attributePath);

        Assert.assertNotNull(
                actualValue,
                "Response attribute is null: " + attributePath);
    }


    // STEP 10: Validate response attribute value

    @And("the response attribute {string} should equal {string}")
    public void responseAttributeShouldEqual(
            String attributePath,
            String expectedValue) {

        Object actualValue =
                response.jsonPath().get(attributePath);

        Assert.assertEquals(
                String.valueOf(actualValue),
                expectedValue,
                "Response attribute value mismatch: " + attributePath);
    }


    // STEP 11: Store response attribute in ScenarioContext

    @And("the response attribute {string} is stored as {string}")
    public void responseAttributeIsStoredAs(
            String attributePath,
            String variableName){

            Object actualValue =
                    response.jsonPath().get(attributePath);

            Assert.assertNotNull(
                    actualValue,
                    "Cannot store null response attribute: " + attributePath);

            ScenarioContext.setValue(
                    variableName,
                    actualValue);

            logger.info(
                    "Stored response attribute {} as {}",
                    attributePath,
                    variableName
            );
        }
}