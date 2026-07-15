#Author: ID-0942
#Date: 31-08-2023

@GroupBooking
Feature: Parkroll Backend Group Booking Validation
  Scenario: Validation for Parkroll Group Booking
    Given User landing on the Group Booking page
    And User click rates and inventory button
    When User select Madison St. Building property in group booking
    And User Edit Default Rate & Parking Spots
    And User Change All Rates to Default
    And User Change Daily Rates
		And User click Update Rates and Sold Out Dates in group booking
		And User again click rates and inventory button
		And User click again reservation button
		And User landing on group booking revation list
