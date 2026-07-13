#Author: ID-0942
#Date: 07-09-2023

@Accounting
Feature: Parkroll Backend Accounting Validation
  Scenario: Validation for Parkroll Accounting
    Given User landing on the Accounting page
    And User select property and filter by date
    When User validate property list
    When User validate reservation booked list
    When User validate reservation cancelled list
