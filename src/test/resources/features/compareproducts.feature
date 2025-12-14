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
Feature: Compare Products
  In order to make informed purchasing decisions
  As a logger in user
  I want to compare multiply products side by side

  @tag1
  Scenario: Compare two MacBook products
    Given I open homepage after logging in
    When I type "MacBook" into the search field and initiate the search
    And I add the product "MacBook Air" to my product comparison
    And I add the product "MacBook Pro" to my product comparison
    And I should see confirmation messages indicating the products were added
    And I navigate to the product comparison page
    Then I should see the "Product Comparison" page with selected products
