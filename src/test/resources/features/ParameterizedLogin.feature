
Feature: Parameterized Login Functionality

  Scenario: Login with valid credentials
    Given the user opens the login application
    When the user enters username "student" and password "Password123"
    And the user submits the login form
    Then the user should see the successful login message

  Scenario: Login with invalid password
    Given the user opens the login application
    When the user enters username "student" and password "incorrectPassword"
    And the user submits the login form
    Then the user should see the invalid password message

  Scenario: Login with invalid username
    Given the user opens the login application
    When the user enters username "wrongUser" and password "Password123"
    And the user submits the login form
    Then the user should see the invalid username message

