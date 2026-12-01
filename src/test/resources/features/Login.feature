
Feature: Login Functionality

  Scenario: Successful login with valid credentials
    Given the user is on the login page
    When the user enters valid username and password
    And the user clicks the login button
    Then the user should successfully log in

  Scenario: Login with invalid password
    Given the user is on the login page
    When the user enters valid username and invalid password
    And the user clicks the login button
    Then an error message should be displayed
