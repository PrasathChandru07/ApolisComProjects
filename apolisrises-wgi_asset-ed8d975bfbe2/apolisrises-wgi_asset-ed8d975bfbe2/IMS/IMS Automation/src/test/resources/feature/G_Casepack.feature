@reg
Feature: IMS

Scenario: Casepack Page

Given User navigate to Casepack page
When User click on add button in Casepack Page
And User give the mandatory fields in Casepack Page
And Click on submit button in Casepack Page
Then Casepack added successfully message is displayed
Then User Search the Casepack
And User click on edit option in Casepack Page
And User edit the fields in Casepack Page
And User click submit button in Casepack Page
Then Casepack updated successfully message is displayed 