@reg

Feature: IMS 

Scenario: Manufacturer Page

Given User navigate to Manufacturer page
When User click on add button Manufacturer page
And User enter the mandatory fields Manufacturer page
And Click on submit button Manufacturer page
Then Manufacturer added successfully message is displayed
Then User Search the Manufacturer
And User click on edit option Manufacturer page
And User edit the fields Manufacturer page
And User click on submit button Manufacturer page
Then Manufacturer updated successfully message is displayed 