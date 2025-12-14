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
Feature: Add to Cart
  In order to buy products
  As a logged in user
  I want to add an item to my shopping cart

  @tag1
  Scenario: Add a valid product to the cart
    Given I am on the homepage to login
    And I am logged in with my valid credentials
    When I search for a product named "HP LP3065"
    And I go to the product detail page "HP LP3065"
    And I set the product quantity to 1
    And I click the Add to Cart button on the product page
    Then I should see a confirmation that the product was added
    And I should see that product in my cart

