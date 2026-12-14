@api @datadriven
Feature: BankSphere Data Driven API Testing

  @post @json
  Scenario: Create multiple posts using JSON test data

    Given data-driven API endpoint is "MOCK_001"
    When the "POST" service is executed for each test case in JSON file "Mock/POST_TestData.json"
    Then all data-driven API responses should match expected results