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
Feature: Shopping Cart Item Removal
  To ensure accurate cart management
  As a registered user
  I want to remove specific products from my shopping cart and erify the updated total price

  @tag1
  Scenario: Verify cart total after removing products
    Given I am on the homepage and logged in
    When I add the product "<prod1>" with a quantity of <quantity1>
    And I also add the product "<prod2>" with a quantity of <quantity2>
    And I remove the item "<productToRemove>" from the cart
    Then the updated total in my cart should display as <expected_price>

    Examples: 
      | prod1  | quantity1 | prod2  | quantity2 | productToRemove | expected_price |  
      | iPhone |     2 | MacBook Air |     2 | iPhone | 2000.00 |
      | MacBook Pro |     1 | HTC Touch HD |     3 | MacBook Pro | 2300.00 |
      | iPod Nano |     2 | Samsung SyncMaster 941BW |     4 | Samsung SyncMaster 941BW | 2500.00 |
      

