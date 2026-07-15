 @assetcategories @reg
Feature: Administration

Scenario: Asset Categories Page

Given User is click on Asset Categories page
When User click add button
And User give the all the details
And Click on the submit button
Then Category added successfully msg is displayed
Then User Search the added asset category
And User click on edit options
And User edit the detail
Then Category updated successfully message is displayed