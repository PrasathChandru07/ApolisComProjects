#Author: ID-0942
#Date: 04-10-2023

@Sales
Feature: Parkroll Backend Sales module Validation
  Scenario: Validation for Parkroll Sales
    Given User landing on the property page
    And User click add button for property add
    And User enter basic information
    And User click required parking options
    And User click required Services
    And User click required Amenities
    And User click required Ride Options
    And User enter locations
    And User enter other details 
    And User enter policies
    And User enter Taxes
		And User click on save button 
		And User search the particular property
		And User adds notes to the property
		And User view the notes
		And User view the property
		And User click on filter button 
		And User filter by state city and status
		