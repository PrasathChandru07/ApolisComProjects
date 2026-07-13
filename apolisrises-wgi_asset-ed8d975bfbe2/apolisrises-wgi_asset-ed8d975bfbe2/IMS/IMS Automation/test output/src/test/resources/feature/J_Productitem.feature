@reg
Feature: IMS

Scenario: Productitem Page

Given User navigate to Productitem page
When User click on add button Productitem page
And User enter the mandatory fields Productitem page
And Click on submit button Productitem page
Then Productitem added successfully message is displayed
Then User Search the Productitem
And User click on edit option Productitem
And User edit the fields Productitem page
And User click on submit button Productitem page
Then Productitem updated successfully message is displayed 
Then User click on Filter button
And User give the required details
Then User click on Clear filter
And User click on Import 
And User give the upload file
And Product Item imported success message is displayed
Then User click on export
