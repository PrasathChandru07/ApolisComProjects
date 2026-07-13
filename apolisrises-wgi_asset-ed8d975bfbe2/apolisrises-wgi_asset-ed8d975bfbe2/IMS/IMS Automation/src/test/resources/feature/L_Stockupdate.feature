@reg
Feature: IMS

Scenario: Stockupdate Page

Given User navigate to Stockupdate page
And User click on property 
And User give the details
Then User click on update
Then Stock Updated successfully message is displayed