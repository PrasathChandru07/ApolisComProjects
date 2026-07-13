@permissions @reg
Feature: Administration

Scenario: Permissions page

Given User click on permissions page
And User give the mandatory fields for add permission
And User click submit button
Then User Permission added successfully message is displayed