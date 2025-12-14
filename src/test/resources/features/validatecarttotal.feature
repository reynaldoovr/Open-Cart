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
Feature: Validate Shopping Cart Total
	In order to ensure accurate billing
	As a registered user
	I want to validate the total price in the shopping cart for multiple products

  @tag1
  Scenario Outline: Verify total price calculation for multiple products
    Given I am logged in home page
    When I add "<product1>" with quantity <qty1> to the cart
    And I add "<product2>" with quantity <qty2> to the cart
    Then the total price in the cart should be <expected_total>


    Examples: 
      | product1  | qty1 | product2  | qty2 | expected_total |  
      | iPhone |     2 | MacBook Air |     2 | 2202.00 |
      | MacBook Pro |     1 | HTC Touch HD |     3 | 4502.00 |
      | iPod Nano |     2 | Samsung SyncMaster 941BW |     4 | 5502.00 |
      
