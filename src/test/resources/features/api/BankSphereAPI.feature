@api
Feature: BankSphere Generic API Automation

  @parabank @get
  Scenario: Retrieve customer and account details

    Given API endpoint is "PARA_001"
    And path parameter "username" is read from config "testUsername"
    And path parameter "password" is read from config "testPassword"
    When the "GET" service is called
    Then the response code should be 200
    And the response attribute "id" should not be null
    And the response attribute "id" is stored as "$customerId"


    Given API endpoint is "PARA_002"
    And path parameter "customerId" is stored value "$customerId"
    When the "GET" service is called
    Then the response code should be 200
    And the response attribute "[0].id" should not be null
    And the response attribute "[0].id" is stored as "$accountId"


    Given API endpoint is "PARA_003"
    And path parameter "accountId" is stored value "$accountId"
    When the "GET" service is called
    Then the response code should be 200
    And the response attribute "id" should not be null
    And the response attribute "id" is stored as "$accountId"


  @mockapi @post
  Scenario: Create a post using JSON payload

    Given API endpoint is "MOCK_001"
    When the "POST" service is called with JSON payload "Mock/MOCK_001.json"
    Then the response code should be 201
    And the response attribute "id" should not be null
    And the response attribute "title" should equal "BankSphere API Automation"


  @mockapi @put
  Scenario: Update a post using JSON payload

    Given API endpoint is "MOCK_002"
    And path parameter "postId" is "1"
    When the "PUT" service is called with JSON payload "Mock/MOCK_002.json"
    Then the response code should be 200
    And the response attribute "id" should equal "1"
    And the response attribute "title" should equal "BankSphere Updated API Automation"


  @mockapi @delete
  Scenario: Delete a post

    Given API endpoint is "MOCK_003"
    And path parameter "postId" is "1"
    When the "DELETE" service is called
    Then the response code should be 200


  @api @manual
  Scenario: Make a bill payment using JSON payload

    Given API endpoint is "PARA_004"
    And query parameter "accountId" is stored value "$accountId"
    And query parameter "amount" is "1.00"
    When the "POST" service is called with JSON payload "Para/PARA_001.json"
    Then the response code should be 200