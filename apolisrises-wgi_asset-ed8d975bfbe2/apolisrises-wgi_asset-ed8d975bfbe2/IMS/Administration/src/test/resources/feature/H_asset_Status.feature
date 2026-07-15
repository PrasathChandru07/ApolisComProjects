@assetstatus @reg
Feature: Administration

Scenario: Asset Status Page

Given User navigate to Asset Status page
When User click on add button asset status page
And User give the mandatory field sasset status page
And Click on submit button asset status page
Then Asset Status added successfully message is displayed
Then User Search the Asset Status 
And User click on edit option asset status page
And User edit the fields asset status page
And User click on submit button asset status page
Then Asset Status updated successfully message is displayed