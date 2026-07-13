Feature: Parkroll Signin and Login Validation

  @Signin
  Scenario: Validation for Parkroll Signin or Register
    Given User landing on the homepage
    And User click on the login button
    When User click on register instantly button
    And User enter valid details  
    And User click create account button
    And User landing on the My order page
    
    @Login
	Scenario: Validation for login with valid credentials
    Given User landing on the home Page
    And User click on the login button for login
    When User enter valid details for login
    And User click on the Stay signed in check box
    And User click signin button and user logged in successfully