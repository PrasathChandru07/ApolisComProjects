@ContentValidation
Feature: Content Validation of Parkroll

  @ExtentParking
  Scenario: Validation of extend parking module in parkroll
    Given User click on the extend parking button in header
    And User enter valid data for extend parking
    When User click on the extend parking button
    And User enter valid billing details and click on proceed on pay button
    And User enter billing details and click on pay now button
    Then User get confirmation id for extend parking
    
  @Howitworks
   Scenario: Validation of How It Works module in parkroll
    Given Validate the Frequently Asked Questions heading
    And Validate Frequently Asked Questions 
    When Validate Pricing Questions
    And Validate What is ParkRoll? Questions
    And Validate Reservations Questions
    Then Validate Parking Pass Questions
    And Validate Accounting/Billing
    Then Validate Rent your Parking Space
    And Validate Group Reservations
    
  @ParkingRentals  
	Scenario: Validation of Parking Rentals module in parkroll
    Given Validate the PARKING RENTALS heading
    And User click on start here button
    When Validate Highlights heading and below paragraphs
    And User enter details and click submit button
    And Validate registered successfully popup
    
  @MyOrders
 	Scenario: Validation of My Orders module in parkroll
    Given Validate the User land on my order page
    And User search booking order
    When User click cancel button
    And User click logout button
    
  @Contactus
 	Scenario: Validation of Contact us module in parkroll
    Given Validate the User land on Contact us page
    And User enter user information
    When User click submit button
    
  @StaticPage  
  Scenario: Validation of Static Pages module in parkroll
    Given User click our story button and land our story page
    And User click Terms and Conditions button and land Terms and Conditions page
    When User click Privacy Policy button and land Privacy Policy page
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

