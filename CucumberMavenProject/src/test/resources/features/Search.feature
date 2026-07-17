Feature: Way2Automation Search

@Smoke
Scenario: Search course
    Given Search field should be present on the Way2Automation website
    When I search for a course "cucumber BDD for Selenium" have price 1000
    Then Course "Cucumber BDD for Selenium & Appium with Live project" should be displayed
    
 @Production
Scenario: Search automation course
    Given Search field should be present on the Way2Automation website
    When I search for a course "Appium" have price 100
    Then Course "Appium with Live project" should be displayed