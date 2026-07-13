@assettype @reg
Feature: Administration

Scenario: Asset Type Page

Given User navigate to Asset Type page
When User click add btn
And User give mandatory fields
And Click submit button
Then Asset Type added successfully message is displayed
Then User Search the Asset Type
And User click edit option
And User edit all the fields
And User click submit btn
Then Asset Type updated successfully message is displayed