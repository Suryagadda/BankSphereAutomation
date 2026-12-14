
@ui @api @integration
Feature: BankSphere UI and API Integration Testing

  Scenario: Validate API account details against UI

    Given customer account details are retrieved through ParaBank API
    When customer logs into ParaBank through UI
    Then UI account details should match API response


  Scenario: Validate UI account details against API

    Given customer logs into ParaBank through UI
    When customer account details are retrieved through UI
    And corresponding account details are retrieved through API
    Then UI and API account information should be identical
