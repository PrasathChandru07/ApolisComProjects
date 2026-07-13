@reg1
Feature: IMS

Scenario: Sub Category Page

Given User navigate to Subcategory page
When User click on add button in Sub category
And User give the mandatory fields in Sub category
And Click on submit button in Sub category
Then Sub category added successfully message is displayed
Then User Search the Sub category
And User click on edit option in Sub category
And User edit the fields in Sub category
And User click on submit button in Sub category page
Then Sub category updated successfully message is displayed 
Then User click on Filter button in Sub category
And User give the required details in Sub category
Then User click on Clear filter in Sub category