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
Feature: Search for a Product
  In order to find products easuly
  As a logged in user
  I want to search for products using the search bar

  @tag1
  Scenario: Remove a product from the cart
    Given I access to the homepage as a registered user
    When I search for the product "HP LP3065"
    Then I should see search results related to "HP LP3065"
    And I should be able to navigate to the product details page for "HP LP3065"
    
 
