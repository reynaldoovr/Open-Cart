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
Feature: Search and Validate Products
  In order to verify product visibility and details
  As a user
  I want to search for various products and validate their details

  @tag1
  Scenario Outline: Search for  product and validate its details
    Given I am in the home page
    When I search for "<product>"
    Then I should see the product "<product>" in the results
    And the product price should be "<price>"

    Examples: 
      | product  | price |
      | MacBook Air |     1202.00 |
      | MacBook Pro |     2000.00 |
      | iPhone |     123.20 |
