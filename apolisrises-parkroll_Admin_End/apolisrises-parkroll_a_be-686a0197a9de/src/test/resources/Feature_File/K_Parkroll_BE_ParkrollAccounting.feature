#Author: ID-0942
#Date: 26-09-2023

@ParkrollAccounting
Feature: Parkroll Backend Parkroll Accounting Validation
  Scenario: Validation for Parkroll Accounting
    Given User landing on the Parkroll Accounting page
    And User filter property list by from and to date
    When User click on reservation booked button on particular property and view the list
    When User click on reservation cancelled button on particular property and view the list