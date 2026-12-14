@ui
Feature: Banking Application Browser Automation

  Scenario: Launch and verify banking application

    Given user launches the banking application

    When user verifies the application title

    Then banking application should be displayed
