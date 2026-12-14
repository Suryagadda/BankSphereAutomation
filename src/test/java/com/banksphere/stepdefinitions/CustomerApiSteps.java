//
//package com.banksphere.stepdefinitions;
//
//import org.testng.Assert;
//
//import com.banksphere.api.config.ApiConfigReader;
//import com.banksphere.api.endpoints.ApiEndpoints;
//import com.banksphere.api.utils.ApiUtils;
//import com.banksphere.config.ConfigReader;
//
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.When;
//import io.cucumber.java.en.Then;
//
//import io.restassured.response.Response;
//import io.restassured.path.json.JsonPath;
//
//import static io.restassured.RestAssured.given;
//
//public class CustomerApiSteps {
//
//    private Response response;
//
//    private int customerId;
//
//    private String requestBody;
//
//    private int accountId;
//
//
//    // Initialize ParaBank API
//    @Given("ParaBank API is initialized")
//    public void paraBankAPIIsInitialized() {
//
//        System.out.println(
//                "ParaBank API initialized"
//        );
//    }
//
//
//    // Customer login
//    @When("customer logs in through ParaBank API")
//    public void customerLogsInThroughParaBankAPI() {
//
//        String username =
//                ConfigReader.getProperty("testUsername");
//
//        String password =
//                ConfigReader.getProperty("testPassword");
//
//        String endpoint =
//                ApiConfigReader.getProperty("parabank.login");
//
//        response =
//
//                given()
//
//                        .spec(ApiUtils.getParaBankRequest())
//
//                        .pathParam("username", username)
//
//                        .pathParam("password", password)
//
//                        .when()
//
//                        .get(endpoint);
//
//        response.then().log().all();
//    }
//
//
//    // Validate customer ID
//    @Then("customer ID should be valid")
//    public void customerIDShouldBeValid() {
//
//        customerId =
//                response.jsonPath().getInt("id");
//
//        System.out.println(
//                "Customer ID: " + customerId
//        );
//
//        Assert.assertTrue(
//                customerId > 0,
//                "Customer ID is invalid"
//        );
//    }
//
//
//    // Retrieve customer accounts
//    @When("customer retrieves accounts for the logged in customer")
//    public void customerRetrievesAccounts() {
//
//        String endpoint =
//                ApiConfigReader.getProperty(
//                        "parabank.customer.accounts"
//                );
//
//        response =
//
//                given()
//
//                        .spec(ApiUtils.getParaBankRequest())
//
//                        .pathParam("customerId", customerId)
//
//                        .when()
//
//                        .get(endpoint);
//
//        response.then().log().all();
//    }
//
//
//    // Validate customer accounts
//    @Then("customer accounts should be available")
//    public void customerAccountsShouldBeAvailable() {
//
//        String body =
//                response.getBody().asString();
//
//        Assert.assertFalse(
//                body.trim().isEmpty(),
//                "Customer accounts response is empty"
//        );
//
//        accountId =
//                response.jsonPath().getInt("[0].id");
//
//        Assert.assertTrue(
//                accountId > 0,
//                "Account ID is invalid"
//        );
//
//        System.out.println(
//                "First Account ID: " + accountId
//        );
//    }
//
//
//    // Initialize Mock API
//    @Given("Mock API is initialized")
//    public void mockAPIIsInitialized() {
//
//        System.out.println(
//                "Mock API initialized"
//        );
//    }
//
//
//    // POST request
//    @When("client creates a post using {string}")
//    public void clientCreatesPost(String fileName) {
//
//        requestBody =
//                ApiUtils.readJsonFile(fileName);
//
//        String endpoint =
//                ApiConfigReader.getProperty(
//                        "mockapi.posts"
//                );
//
//        response =
//
//                given()
//
//                        .spec(ApiUtils.getMockApiRequest())
//
//                        .body(requestBody)
//
//                        .when()
//
//                        .post(endpoint);
//
//        response.then().log().all();
//    }
//
//
//    // PUT request
//    @When("client updates post {int} using {string}")
//    public void clientUpdatesPost(
//            int postId,
//            String fileName) {
//
//        requestBody =
//                ApiUtils.readJsonFile(fileName);
//
//        String endpoint =
//                ApiConfigReader.getProperty(
//                        "mockapi.post.byid"
//                );
//
//        response =
//
//                given()
//
//                        .spec(ApiUtils.getMockApiRequest())
//
//                        .pathParam("postId", postId)
//
//                        .body(requestBody)
//
//                        .when()
//
//                        .put(endpoint);
//
//        response.then().log().all();
//    }
//
//
//    // DELETE request
//    @When("client deletes post {int}")
//    public void clientDeletesPost(int postId) {
//
//        String endpoint =
//                ApiConfigReader.getProperty(
//                        "mockapi.post.byid"
//                );
//
//        response =
//
//                given()
//
//                        .spec(ApiUtils.getMockApiRequest())
//
//                        .pathParam("postId", postId)
//
//                        .when()
//
//                        .delete(endpoint);
//
//        response.then().log().all();
//    }
//
//
//    // Common status code validation
//    @Then("API response status should be {int}")
//    public void apiResponseStatusShouldBe(int statusCode) {
//
//        Assert.assertEquals(
//                response.getStatusCode(),
//                statusCode,
//                "API status code mismatch"
//        );
//
//        System.out.println(
//                "Validated status code: " + statusCode
//        );
//    }
//
//
//    // Validate POST response
//    @Then("response should contain the submitted post details")
//    public void responseShouldContainSubmittedPostDetails() {
//
//        JsonPath expected =
//                new JsonPath(requestBody);
//
//        Assert.assertTrue(
//                response.jsonPath().getInt("id") > 0,
//                "Created post ID is invalid"
//        );
//
//        Assert.assertEquals(
//                response.jsonPath().getInt("userId"),
//                expected.getInt("userId")
//        );
//
//        Assert.assertEquals(
//                response.jsonPath().getString("title"),
//                expected.getString("title")
//        );
//
//        Assert.assertEquals(
//                response.jsonPath().getString("body"),
//                expected.getString("body")
//        );
//
//        System.out.println(
//                "POST response validation successful"
//        );
//    }
//
//
//    // Validate PUT response
//    @Then("response should contain the updated post details")
//    public void responseShouldContainUpdatedPostDetails() {
//
//        JsonPath expected =
//                new JsonPath(requestBody);
//
//        Assert.assertEquals(
//                response.jsonPath().getInt("id"),
//                1
//        );
//
//        Assert.assertEquals(
//                response.jsonPath().getInt("userId"),
//                expected.getInt("userId")
//        );
//
//        Assert.assertEquals(
//                response.jsonPath().getString("title"),
//                expected.getString("title")
//        );
//
//        Assert.assertEquals(
//                response.jsonPath().getString("body"),
//                expected.getString("body")
//        );
//
//        System.out.println(
//                "PUT response validation successful"
//        );
//    }
//
//}
