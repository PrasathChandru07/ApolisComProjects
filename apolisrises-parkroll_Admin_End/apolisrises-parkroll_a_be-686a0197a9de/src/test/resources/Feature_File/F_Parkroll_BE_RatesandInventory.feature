#Author: ID-0942
#Date: 10-08-2023

@RatesandInventory
Feature: Parkroll Backend Rates & Inventory Validation
  Scenario: Validation for Parkroll Rates and Inventory
    Given User landing on the Rates and Inventory page
    And User select Madison St. Building property 
    When User validate Base Inventory and Rates
    When User validate Change Daily Inventory and Rates to Default
    When User validate Daily Inventory Exceptions
    When User validate Rates and Blackouts 
    When User validate Filter by Date
    When User validate Exception
    When User validate Daily Rates
    When User click Update Rates and Sold Out Dates
  