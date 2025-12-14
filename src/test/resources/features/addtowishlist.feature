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
Feature: Add to Wish List
	In order to keep track of products I like
	As a logged in user
	I want to add products to my wish list

  @tag1
  Scenario: Add a product to the wish list
    Given I have opened the homepage after logging in
    When I look for the product "HP LP3065"
    And I add the product "HP LP3065" to my wish list
    And I should see a confirmation message indicating the product was added
    Then The product "HP LP3065" should be in my wish list
