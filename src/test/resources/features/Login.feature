
@ui
Feature: Banking Application Login

  Background:
    Given user is on the banking login page

  @smoke @positive
  Scenario: Login with valid credentials

    When user logs in with valid credentials
    Then user should see the accounts overview

  @negative
  Scenario Outline: Login with invalid credentials

    When user logs in with username "<username>" and password "<password>"
    Then user should see the login error message

    Examples:
      | username       | password       |
      | InvalidUser123 | WrongPass123   |
      | WrongUser456   | InvalidPass456 |
