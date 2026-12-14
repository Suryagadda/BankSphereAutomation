
@ui @account
Feature: ParaBank Account Creation

  Scenario: Create a new checking account

    Given customer is logged into ParaBank
    When customer opens new account
    And customer selects "CHECKING" account type
    And customer selects an existing funding account
    And customer submits new account request
    Then new account should be created successfully
