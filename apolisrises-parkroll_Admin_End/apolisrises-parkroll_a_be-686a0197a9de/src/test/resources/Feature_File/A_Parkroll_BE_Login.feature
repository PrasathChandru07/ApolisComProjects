#Author: ID-0942
#Date: 09-08-2023

@Login
Feature: Parkroll Backend Login Validation
  Scenario: Validation for Parkroll Login
    Given User landing on the Login page
    And User enter valid details  
    When User click submit button
    And User enter dashboard and get login successful toaster

