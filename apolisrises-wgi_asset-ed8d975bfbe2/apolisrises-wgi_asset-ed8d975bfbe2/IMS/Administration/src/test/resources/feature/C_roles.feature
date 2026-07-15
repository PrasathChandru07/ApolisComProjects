@roles @reg
Feature: Administration

Scenario: Roles Page

Given User is click on Roles page
When User enters to roles page click on add button
And User give the mandatory fields
And Click on submit button
Then Role added successfully message is displayed
Then User Search the role
Then Role updated successfully message is displayed