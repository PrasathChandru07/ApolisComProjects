@reg4
Feature: IMS

Scenario: GLCode Page

Given User navigate to GLCode page
When User click add btn
And User give mandatory fields
And Click submit button
Then GLCode added successfully message is displayed
Then User Search the GLCode
And User click edit option
And User edit all the fields
And User click submit btn
Then GLCode updated successfully message is displayed