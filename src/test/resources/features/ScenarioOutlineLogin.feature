
Feature: Login using Scenario Outline

  Scenario Outline: Login with different credentials
    Given the user opens the login application
    When the user enters username "<username>" and password "<password>"
    And the user submits the login form
    Then the user should see "<expectedMessage>"

  Examples:
    | username  | password          | expectedMessage           |
    | student   | Password123       | Logged In Successfully     |
    | student   | incorrectPassword | Your password is invalid!  |
    | wrongUser | Password123       | Your username is invalid!  |
