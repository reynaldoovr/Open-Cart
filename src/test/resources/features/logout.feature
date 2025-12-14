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
Feature: Logout
	In order to ensure user account security
	As a logged-in user
	I want to log out of my account and invalidate my session

  @tag1
  Scenario: Logout successful
    Given I am logged into my account
    When I navigate to the "Logout" option
    Then I should be logged out
    And I should see the "You have been logged off your account. It is now safe to leave the computer." confirmation message
    And I should be redirected to the homepage

