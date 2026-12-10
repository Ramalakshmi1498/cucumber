
Feature: Adactin Hotel Login Functionality

  Scenario: Verify login with valid credentials

    Given user is on the Adactin login page
    When user enters valid username and password
    And user clicks the login button
    Then user should navigate to the Search Hotel page

