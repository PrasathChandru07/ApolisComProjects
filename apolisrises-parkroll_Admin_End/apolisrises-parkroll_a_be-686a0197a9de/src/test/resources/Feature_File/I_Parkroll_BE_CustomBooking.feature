#Author: ID-0942
#Date: 08-09-2023

@CustomBooking
Feature: Parkroll Backend Custom Booking Validation
  Scenario: Validation for Parkroll Custom Booking
    Given User landing on the Custom Booking page
    And User validate filter and select property
    And User search valid reservation id
    And User click reservation id and validate online booking 
    And User click offline booking button
    And User validate filter and select property of offline booking
    And User search valid reservation id of offline booking
    And User click reservation id and validate offline booking 