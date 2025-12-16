@smoke @regression
Feature: Product Management
  As a user
  I want to view and manage products
  So that I can add items to my cart

  Background:
    Given user is on the login page
    When user logs in with username "standard_user" and password "secret_sauce"
    Then user should be redirected to products page

  @products @positive
  Scenario: View products on products page
    Then products page title should be "Products"
    And user should see 6 products

  @products @positive
  Scenario: Add single product to cart
    When user adds product at index 0 to cart
    Then cart should show "1" item

  @products @positive
  Scenario: Add multiple products to cart
    When user adds product at index 0 to cart
    And user adds product at index 1 to cart
    And user adds product at index 2 to cart
    Then cart should show "3" item

  @products @logout
  Scenario: Logout after viewing products
    When user clicks on logout
    Then user is on the login page
