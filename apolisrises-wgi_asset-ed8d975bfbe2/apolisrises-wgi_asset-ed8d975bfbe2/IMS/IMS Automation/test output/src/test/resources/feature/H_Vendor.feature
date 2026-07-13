@reg
Feature: IMS

Scenario: Vendor Page

Given User navigate to Vendor page
When User click on add button Vendor page
And User enter the mandatory fields Vendor page
And Click on submit button Vendor page
Then Vendor added successfully message is displayed
Then User Search the Vendor
And User click on edit option Vendor page
And User edit the fields Vendor page
And User click on submit button Vendor page
Then Vendor updated successfully message is displayed 