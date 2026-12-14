
package com.banksphere.stepdefinitions;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.testng.Assert;

import com.banksphere.api.config.ApiConfigReader;
import com.banksphere.api.utils.JsonDataReader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DataDrivenApiSteps {

    private static final Logger logger =
            LogManager.getLogger(DataDrivenApiSteps.class);

    private String baseUrl;
    private String endpoint;
    private String httpMethod;

    private List<Map<String, Object>> testCases;

    private final List<Response> responses =
            new ArrayList<>();


    // STEP 1: Select API endpoint

    @Given("data-driven API endpoint is {string}")
    public void dataDrivenApiEndpointIs(String endpointId) {

        baseUrl = ApiConfigReader.getProperty(
                endpointId + ".baseUrl"
        );

        endpoint = ApiConfigReader.getProperty(
                endpointId + ".endpoint"
        );

        logger.info("Base URL: {}", baseUrl);
        logger.info("Endpoint: {}", endpoint);
    }


    // STEP 2: Execute API for every JSON test case

    @When("the {string} service is executed for each test case in JSON file {string}")
    public void executeServiceForEachTestCase(
            String method,
            String jsonFileName) {

        httpMethod = method.toUpperCase();

        testCases =
                JsonDataReader.readTestCases(jsonFileName);

        responses.clear();

        Assert.assertFalse(
                testCases.isEmpty(),
                "No test cases found in JSON file"
        );

        int count = 1;

        for (Map<String, Object> testCase : testCases) {

            logger.info(
                    "\n========== Test Case " + count + " =========="
            );

            logger.info(
                    "Test Name: " + testCase.get("testCase")
            );

            // Read request data

            Object requestData =
                    testCase.get("request");

            RequestSpecification request =
                    RestAssured.given()
                            .baseUri(baseUrl)
                            .accept(ContentType.JSON)
                            .contentType(ContentType.JSON);

            // Add path parameters if provided

            Object pathData =
                    testCase.get("pathParams");

            if (pathData instanceof Map<?, ?>) {

                Map<?, ?> pathParams = (Map<?, ?>) pathData;

                for (Map.Entry<?, ?> entry :
                        pathParams.entrySet()) {

                    request.pathParam(
                            String.valueOf(entry.getKey()),
                            entry.getValue()
                    );
                }
            }

            // Add query parameters if provided

            Object queryData =
                    testCase.get("queryParams");

            if (queryData instanceof Map<?, ?>) {

                Map<?, ?> queryParams = (Map<?, ?>) queryData;

                for (Map.Entry<?, ?> entry :
                        queryParams.entrySet()) {

                    request.queryParam(
                            String.valueOf(entry.getKey()),
                            entry.getValue()
                    );
                }
            }

            // Add request body when available

            if (requestData != null) {

                String requestBody =
                        JsonDataReader.convertToJson(requestData);

                request.body(requestBody);
            }

            // Execute API based on HTTP method

            Response response;

            switch (httpMethod) {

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
                            "Unsupported HTTP method: " + httpMethod
                    );
            }

            responses.add(response);

            logger.info(
                    "HTTP Method: {}",
                    httpMethod
            );

            logger.info(
                    "API response status: {}",
                    response.getStatusCode()
            );

            logger.info(
                    "API response time: {} ms",
                    response.getTime()
            );

            count++;
        }
    }


    // STEP 3: Validate all responses

    @Then("all data-driven API responses should match expected results")
    public void validateAllDataDrivenResponses() {

        Assert.assertEquals(
                responses.size(),
                testCases.size(),
                "Number of API responses does not match test cases"
        );

        for (int i = 0; i < testCases.size(); i++) {

            Map<String, Object> testCase =
                    testCases.get(i);

            Map<String, Object> expected =
                    (Map<String, Object>) testCase.get("expected");

            Response response = responses.get(i);

            logger.info(
                    "Validating test case: {}",
                    testCase.get("testCase")
            );

            // Validate status code

            int expectedStatus =
                    ((Number) expected.get("statusCode")).intValue();

            Assert.assertEquals(
                    response.getStatusCode(),
                    expectedStatus,
                    "Status code mismatch for: "
                            + testCase.get("testCase")
            );

            // Validate expected response attributes

            for (Map.Entry<String, Object> entry :
                    expected.entrySet()) {

                String attribute = entry.getKey();

                if (attribute.equals("statusCode")) {
                    continue;
                }

                Object expectedValue = entry.getValue();

                Object actualValue =
                        response.jsonPath().get(attribute);

                Assert.assertNotNull(
                        actualValue,
                        "Missing response attribute: " + attribute
                );

                Assert.assertEquals(
                        String.valueOf(actualValue),
                        String.valueOf(expectedValue),
                        "Response mismatch for attribute: " + attribute
                                + " in test case: "
                                + testCase.get("testCase")
                );
            }

            logger.info(
                    "PASSED: {}",
                    testCase.get("testCase")
            );
        }
    }
}
