@vendors @reg
Feature: Administration

Scenario: Vendors Page

Given User navigate to Vendors page
When User click on add button Vendors page
And User enter the mandatory fields Vendors page
And Click on submit button Vendors page
Then Vendors added successfully message is displayed
Then User Search the Vendors
And User click on edit option Vendors page
And User edit the fields Vendors page
And User click on submit button Vendors page
Then Vendors updated successfully message is displayed 
Then User click on Filter button Vendors page
And User give the required details Vendors page
Then User click on Clear filter Vendors page