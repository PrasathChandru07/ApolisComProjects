@servicemap @reg
Feature: Administration

Scenario: Service Map Page

Given User navigate to Service Map page
When User click on add button in Service Map
And User give the mandatory fields in Service Map
And Click on submit button in Service Map
Then Service Map added successfully message is displayed
Then User Search the Service Map
And User click on edit option in Service Map
And User edit the fields in Service Map
And User click on submit button in Service Map page
Then Service Map updated successfully message is displayed 
Then User click on Filter button in Service Map
And User give the required details in Service Map
Then User click on Clear filter in Service Map