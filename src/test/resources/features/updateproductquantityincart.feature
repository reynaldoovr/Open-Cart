#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more Given,When,Then steps
#Scenario Outline: List of steps for data-driven as an Examples and <placeholder>
#Examples: Container for s table
#Background: List of steps run before each of the scenarios
#""" (Doc Strings)
#| (Data Tables)
#@ (Tags/Labels):To group Scenarios
#<> (placeholder)
#""
## (Comments)
#Sample Feature Definition Template
@tag
Feature: Update Product Quantity in Shopping Cart
  To manage product quantities efficiently
  As a registered user
  I want to update the quantity of products in the shopping cart and verify total

  @tag1
  Scenario Outline: Modify product Quantity in the cart and verify the total
    Given I am logged into the homepage
    When I search "<product>" and add <initial_quantity> units to the cart
    And I update the quantity of "<product>" in the cart to <new_quantity>
    Then the total price should be <expected_total>

    Examples: 
      | product  | initial_quantity | new_quantity  | expected_total |
      | MacBook Air |     1 | 2 | 2000.00 |
      | iPhone |     2 | 4    | 2404.00 |
      | MacBook Pro |     1 | 3    | 8404.00 |
