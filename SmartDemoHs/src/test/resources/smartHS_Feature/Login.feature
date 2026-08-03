Feature: Smart Hospital Website Login  

Scenario:Login Using valid credentials
    Given user is on Smarthospital Login page
    When user enters username "pat1"
    And user enters password "password"
    And user click on sign-in button
    Then user navigate to dashboadr page
    