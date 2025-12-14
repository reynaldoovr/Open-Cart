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
Feature: Change Password
  In order to maintain the security of my account
  As a logged-in user
  I want to be able to change my password

  @tag1
  Scenario: Change Password
    Given I am logged into my account and on the password page
    When I set a new password as "universitat"
    And I confirm the new password as "universitat"
    And I click on the "Continue" button
    Then I should see a message "Success: Your password has been successfully updated."


