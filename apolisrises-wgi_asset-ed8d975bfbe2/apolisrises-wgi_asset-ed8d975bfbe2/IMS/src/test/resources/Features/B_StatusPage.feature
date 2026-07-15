@status @reg
Feature: PreventiveMaintenance

Scenario: Status page
Given User click on status
Then User Navigate to PM status
Then User click on add status
And  User enter the mandatory fields
Then User verify add status success message
Then User edit the pm status values
Then User verify edit status success message
Then User verify status pmvalues 
