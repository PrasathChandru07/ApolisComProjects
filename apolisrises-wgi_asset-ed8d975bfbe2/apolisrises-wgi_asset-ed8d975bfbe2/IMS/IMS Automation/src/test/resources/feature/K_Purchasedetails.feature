@reg
Feature: IMS

Scenario: Purchasedetails Page

Given User navigate to Purchasedetails page
When User click on add button Purchasedetails page
And User enter the mandatory fields Purchasedetails page
And Click on submit button Purchasedetails page
Then Purchasedetails added successfully message is displayed
Then User Search the Purchasedetails
And User click on edit option Purchasedetails
And User edit the fields Purchasedetails page
And User click on submit button Purchasedetails page
Then Purchasedetails updated successfully message is displayed 
Then User click on Filter button in Purchasedetails page 
And User give the required details in purchadedetails page
Then User click on Clear filter in purchasedetails page
And User click on Import in purchasedetails page
And User give the upload file in purchasedetails page
And Purchase details imported success message is displayed
Then User click on export in purchasedetails page