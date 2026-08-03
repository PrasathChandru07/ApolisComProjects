Feature: Book Appointment

  Background:
    Given user is on Appointment page

  Scenario: Book appointment Form
    When user selects specialist "Gastroenterologists"
    And user selects doctor "Amit Singh (9009)"
    And user selects shift "Morning"
    And user selects appointment date "04-08-2026"
    And user selects time slot "11:20 AM"
    And user enters appointment message
      | Check overall health                                   |
      | Evaluate fever, cough, headache, fatigue, or body pain |
      | Monitor blood pressure, diabetes, and cholesterol      |
      | Recommend blood tests or scans if needed               |
      | Refer the patient to a specialist if required          |
    And user enters alternate address "No.25, Gandhi Street, Chennai - 600001"
    And user clicks Book Appointment button
    And user enters patient details "Chandru" "chandraprasaths34@gmail.com" "9876543210"
    And user clicks Book Appointment button on completed page
    Then appointment should be booked successfully
