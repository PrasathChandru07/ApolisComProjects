@locations @reg
Feature: Administration

Scenario: Locations Page

Given User navigate to Locations page
When User click on add button in Locations Page
And User give the mandatory fields in Locations Page
And Click on submit button in Locations Page
Then Locations added successfully message is displayed
Then User Search the Locations
And User click on edit option in Locations Page
And User edit the fields in Locations Page
And User click submit button in Locations Page
Then Locations updated successfully message is displayed 
Then User click on Filter button in Locations Page
And User give the required details in Locations Page
Then User click on Clear filter in Locations Page