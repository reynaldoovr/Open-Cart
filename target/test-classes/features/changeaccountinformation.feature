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
Feature: Change Account Information
  In order to keep my personal information up-to-date
  AS a logged-in user
  I want to update my account information

  @tag1
  Scenario: Update account information
    Given I am logged into my account to edit personal details
    When I go to the "Edit Account" section
    And I modify "First Name" field to "Roman"
    And I modify "Last Name" field to "Arda"
    And I press the "Continue" button to save changes
    Then I should receive a success message "Success: Your account has been successfully updated."
    

