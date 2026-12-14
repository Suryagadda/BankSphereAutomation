@ui @registration

Feature: Customer Registration

  Scenario: Register with valid customer details
    Given user is on ParaBank registration page
    When user registers with valid customer details
    Then registration should be successful

  Scenario: Register without first name
    Given user is on ParaBank registration page
    When user submits registration without first name
    Then first name validation error should be displayed

  Scenario: Register with mismatched passwords
    Given user is on ParaBank registration page
    When user submits registration with mismatched passwords
    Then password mismatch validation error should be displayed