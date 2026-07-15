@manufacturers @reg

Feature: Administration

Scenario: Manufacturers Page

Given User navigate to Manufacturers page
When User click on add button Manufacturers page
And User enter the mandatory fields Manufacturers page
And Click on submit button Manufacturers page
Then Manufacturers added successfully message is displayed
Then User Search the Manufacturers
And User click on edit option Manufacturers page
And User edit the fields Manufacturers page
And User click on submit button Manufacturers page
Then Manufacturers updated successfully message is displayed 
Then User click on Filter button Manufacturers page
And User give the required details Manufacturers page
Then User click on Clear filter Manufacturers page