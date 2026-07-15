@servicevendors @reg
Feature: Administration

Scenario:  Service Vendors Page

Given User navigate to Service Vendors page
When User click on add button Service Vendors page
And User enter the mandatory fields Service Vendors page
And Click on submit button Service Vendors page
Then Service Vendors added successfully message is displayed
Then User Search the Service Vendors
And User click on edit option Service Vendors page
And User edit the fields Service Vendors page
And User click on submit button Service Vendors page
Then Service Vendors updated successfully message is displayed 
Then User click on Filter button Service Vendors page
And User give the required details Service Vendors page
Then User click on Clear filter Service Vendors page