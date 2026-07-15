@reg3
Feature: IMS

Scenario: Department Page

Given User is click on Department page
When User enters to Department page click on add button
And User give the mandatory fields
And Click on submit button
Then Department added successfully message is displayed
Then User Search the Department
Then Department updated successfully message is displayed