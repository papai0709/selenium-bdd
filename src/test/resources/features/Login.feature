@smoke @regression
# Author: Jay

Feature: User Login
  As a user
  I want to login to the application
  So that I can access the products

  Background:
    Given user is on the login page

  @positive @login
  Scenario: Successful login with valid credentials
    When user logs in with username "standard_user" and password "secret_sauce"
    Then user should be redirected to products page
    And products page title should be "Products"
    And user should see 6 products

  @negative @login
  Scenario: Login with invalid username
    When user logs in with username "invalid_user" and password "secret_sauce"
    Then error message "Username and password do not match" should be displayed

  @negative @login
  Scenario: Login with invalid password
    When user logs in with username "standard_user" and password "invalid_password"
    Then error message "Username and password do not match" should be displayed

  @negative @login
  Scenario: Login with empty credentials
    When user clicks on login button
    Then error message "Username is required" should be displayed

  # Scenario Outline Example
  @negative @login @outline
  Scenario Outline: Login with different invalid credentials
    When user enters username "<username>"
    And user enters password "<password>"
    And user clicks on login button
    Then error message should be displayed

    Examples:
      | username        | password      |
      | locked_out_user | secret_sauce  |
      |                 | secret_sauce  |
      | standard_user   |               |
      | invalid_user    | wrong_pass    |

  @positive @login @outline
  Scenario Outline: Successful login for different valid users
    When user logs in with username "<username>" and password "<password>"
    Then user should be redirected to products page
    And products page title should be "Products"

    Examples:
      | username                | password     |
      | standard_user           | secret_sauce |
      | problem_user            | secret_sauce |
      | performance_glitch_user | secret_sauce |

  @positive @login
  Scenario: Successful login with performance glitch user
    When user logs in with username "performance_glitch_user" and password "secret_sauce"
    Then user should be redirected to products page
    And products page title should be "Products"

   @edge @SingleExample @locked
    Scenario: Login and print message
     Then just print message



