Feature: Way2Automation Search

Scenario: Search course
    Given Search field should be present on the Way2Automation website
    When I search for a course "cucumber BDD for Selenium" have price 1000
    Then Course "Cucumber BDD for Selenium & Appium with Live project" should be displayed