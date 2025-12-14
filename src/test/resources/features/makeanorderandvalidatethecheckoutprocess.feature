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
#      | MacBook Pro |     2 | Roman    | Ardanuy | carrer uab | mollet | 080910 | Spain | Barcelona | Your order has been placed! |
@tag
Feature: Making an order and validating the checkout process
  As an authenticated user,
  I want to place an order,
  To complete the checkout process in the shop.

  @tag1
  Scenario Outline: Make an order with different payment details
    Given I am authenticated into the homepage
    When I search for "<product>" and add <quantity> units to the cart
    And I proceed to checkout
    And I fill in the payment details: "<firstName>", "<lastName>", "<address>", "<city>", "<postalCode>", "<country>", "<region>"
    And I confirm the payment method
    Then I should see the success message "<confirmationMessage>"


    Examples: 
      | product  | quantity | firstName  | lastName | address | city | postalCode | country | region |confirmationMessage |
      | iPod Classic |     3 | Reynaldo | Ventocilla | carrer uni | sabadell | 050607 | Spain | Barcelona | Your order has been placed! |
