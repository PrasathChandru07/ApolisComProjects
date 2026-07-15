#Author: ID-0942
#Date: 11-08-2023
@Reservations
Feature:  Parkroll Backend Reservations Validation
  Scenario: Validation for Parkroll Reservations
    Given User landing on the Reservations page
    And User click reservation id 
    When User click email notification button
    When User get success toaster
    When User search reservation id
    And User click Refund Reservation? button
    And user enter refund amount
    And User click Refund Reservation? button for refund
		When User search other reservation id
		And User click Cancel Reservation? button
    And user enter cancellation amount for Cancel Reservation?
    And User click Cancel Reservation? button for refund
    And User click filter button
    And User enter required details
    And user click clear button
    