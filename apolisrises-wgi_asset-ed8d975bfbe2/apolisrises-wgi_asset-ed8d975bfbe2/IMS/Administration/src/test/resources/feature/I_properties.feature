@properties @reg
Feature: Administration

Scenario: Properties Page

Given User navigate to Properties page
When User click on add button Properties page
And User enter the mandatory fields properties page
And Click on submit button properties page
Then Properties added successfully message is displayed
Then User Search the Properties
And User click on edit option properties page
And User edit the fields properties page
And User click on submit button properties page
Then Properties updated successfully message is displayed