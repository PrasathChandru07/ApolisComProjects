Feature: Patient Login 

Scenario: Login with valid credentials
  Given User is on Patient Login Page
  When User enters username "pat1"
  And User enters password "password"
  And User clicks Login button
  Then User should login successfully