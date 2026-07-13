@reg3
Feature: IMS

Scenario: Storetype Page

Given User is click on Storetype page
When User click add button
And User give the all the details
And Click on the submit button
Then Storetype added successfully msg is displayed
Then User Search the added Storetype
And User click on edit options
And User edit the details
Then Storetype updated successfully message is displayed