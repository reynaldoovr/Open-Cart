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
Feature: Remove from Cart
  In order to manage my shopping cart
  As a logged in user
  I want to remove an item from my shopping cart

  @tag1
  Scenario: Remove a product from the cart
    Given I have navigated to the homepage as a registered user
    And the product "HP LP3065" is already in my shopping cart
    When I navigate to my shopping cart page
    And I remove the product "HP LP3065" from my cart
    Then The product "HP LP3065" should no longer be in my cart
    And I should see a message indicating is empty my cart

