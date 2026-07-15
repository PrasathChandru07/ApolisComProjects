@pmprogramchecklist @reg
Feature: Preventive Maintenance

Scenario: PM Program Checklist Page
Given User click on PM Program Checklist Page 
And User click on add program checklist
Then User verify addprogramcl successmsg
Then User edit pmprogracl values
And User verify editprogracl successmsg
Then User verify pmcl values
Then User verify pmcl filter 
