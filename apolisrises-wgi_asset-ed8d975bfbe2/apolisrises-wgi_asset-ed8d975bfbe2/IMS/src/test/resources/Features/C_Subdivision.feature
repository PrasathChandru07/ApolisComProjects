@pmsubdivision @reg
Feature: PreventiveMaintenance

Scenario: Subdivision page
Given User click on Subdivision
Then User click on add subdivision
And User verify add subdivision successmsg
Then User edit pmsubdivision values
And User verify editsubdivision successmsg
Then User verify subdivision pmvalues