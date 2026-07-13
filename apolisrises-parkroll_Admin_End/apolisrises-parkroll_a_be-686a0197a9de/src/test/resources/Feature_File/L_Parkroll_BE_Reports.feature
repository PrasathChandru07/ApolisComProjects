#Author: ID-0942
#Date: 27-09-2023

@Reports
Feature: Parkroll Backend Reports Validation
  Scenario: Validation for Parkroll Reports
    Given User landing on the Reports page
    And User select all properties
    When User validate the reports by monthly quarterly filters
