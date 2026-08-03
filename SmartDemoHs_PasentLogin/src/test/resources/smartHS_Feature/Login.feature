Feature: Smart Hospital PasentLogin Website Login  

Scenario:Login Using valid credentials
    Given user is on Smarthospital Login page
    When user enters username
    And user enters password
    And user click on sign-in button
    Then user navigate to dashboadr page
    