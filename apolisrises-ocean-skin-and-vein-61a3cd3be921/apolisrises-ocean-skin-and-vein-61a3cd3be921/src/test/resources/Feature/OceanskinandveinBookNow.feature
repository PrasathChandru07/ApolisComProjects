@Appointment @staticPage
Feature: Booking for a doctor appointment in Ocean skin and vein

  Scenario: Verify request an appointment
    Given User click request an appointment 
    Then User enter details for an appointment
    Then User click submit button
		