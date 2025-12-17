@regression @datatable
Feature: User Login with DataTable
  As a user
  I want to test login with multiple user credentials using DataTable
  So that I can verify different user scenarios

  @datatable @login  @SingleExample
  Scenario: Login with multiple users using DataTable
    Given user is on the login page
    When user logs in with the following credentials:
      | username                | password     | shouldSucceed |
      | standard_user           | secret_sauce | true          |
      | problem_user            | secret_sauce | true          |
      | performance_glitch_user | secret_sauce | true          |
      | locked_out_user         | secret_sauce | false         |
      | invalid_user            | wrong_pass   | false         |
