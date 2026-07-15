@rooms @reg
Feature: Administration

Scenario: Rooms Page

Given User navigate to  Rooms page
When User click on add button in rooms page
And User give the mandatory fields in rooms page
And Click on submit button in rooms page
Then  Rooms added successfully message is displayed
Then User Search the  Rooms
And User click on edit option in rooms page
And User edit the fields in rooms page
And User click on submit button in rooms page
Then  Rooms updated successfully message is displayed 
Then User click on Filter button in rooms page
And User give the required details in rooms page
Then User click on Clear filter in rooms page