#Author: ID-0942
#Date: 28-08-2023

@PropertyDetails
Feature: Parkroll Backend Property Details Validation
  Scenario: Validation for Parkroll Property Details
    Given User landing on the Property Details page and property list shown
    And User click a property and landed on location info page
    When User click location details button and validate the details
 		When User click additional admins button and validate the details