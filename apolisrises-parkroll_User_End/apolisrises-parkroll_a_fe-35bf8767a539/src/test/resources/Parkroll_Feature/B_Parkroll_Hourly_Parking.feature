@HourlyParking
Feature: Parkroll Hourly Parking Validation

 @ExtentParking
  @Manhattan
  Scenario: Validation of manhattan property hourly parking
    Given User landing on the Parkroll homepage
    And User enter location(manhattan) 
    When User enter arrive after and exit before date
    And User click on courtyard edgewater nyc area book now button
    And User validate property details and click book now button
    Then User validate parking times and select parking type, then click proceed to checkout button
    And User enter checkout details and card details
    And User click pay button
    And User get Reservation confirmation id

  @Lax
  Scenario: Validation of Losangeles property hourly parking
   Given User landing on the Parkroll homepage and enter location(Losangeles)
    When User enter arrive after and exit before date on Losangeles
    And User click on Sonesta LAX book now button
    And User validate property details and click book now button on Losangeles
    Then User validate parking time and select parking type, then click proceed to checkout button
    And User enter checkout details and card details on Losangeles
    And User click pay button on Losangeles
    And User get Reservation confirmation id on Losangeles
    
    @Pasadena
  Scenario: Validation of Pasadena property hourly parking
   Given User landing on the Parkroll homepage and enter location(Pasadena)
    When User enter arrive after and exit before date on Pasadena
    And User click on Pasadena book now button
    And User validate property details and click book now button on Pasadena
    Then User validate parking time and select parking type, then click proceed to checkout button(Pasadena)
    And User enter checkout details and card details on Pasadena
    And User click pay button on Pasadena
    And User get Reservation confirmation id on Pasadena
    
    @Hollywood
  Scenario: Validation of Hollywood property hourly parking
   Given User landing on the Parkroll homepage and enter location(Hollywood)
    When User enter arrive after and exit before date on Hollywood
    And User click on Hollywood book now button
    And User validate property details and click book now button on Hollywood
    Then User validate parking time and select parking type, then click proceed to checkout button(Hollywood)
    And User enter checkout details and card details on Hollywood
    And User click pay button on Hollywood
    And User get Reservation confirmation id on Hollywood
    
    @Weehawken
  Scenario: Validation of Weehawken property hourly parking
   Given User landing on the Parkroll homepage and enter location(Weehawken)
    When User enter arrive after and exit before date on Weehawken
    And User click on Weehawken book now button
    And User validate property details and click book now button on Weehawken
    Then User validate parking time and select parking type, then click proceed to checkout button(Weehawken)
    And User enter checkout details and card details on Weehawken
    And User click pay button on Weehawken
    And User get Reservation confirmation id on Weehawken
    
    @Newyork
  Scenario: Validation of Newyork property hourly parking
   Given User landing on the Parkroll homepage and enter location(Newyork)
    When User enter arrive after and exit before date on Newyork
    And User click on Newyork book now button
    And User validate property details and click book now button on Newyork
    Then User validate parking time and select parking type, then click proceed to checkout button(Newyork)
    And User enter checkout details and card details on Newyork
    And User click pay button on Newyork
    And User get Reservation confirmation id on Newyork
    
    @mci_kansas
  Scenario: Validation of mci_kansas property hourly parking
   Given User landing on the Parkroll homepage and enter location(mci_kansas)
    When User enter arrive after and exit before date on mci_kansas
    And User click on mci_kansas book now button
    And User validate property details and click book now button on mci_kansas
    Then User validate parking time and select parking type, then click proceed to checkout button(mci_kansas)
    And User enter checkout details and card details on mci_kansas
    And User click pay button on mci_kansas
    And User get Reservation confirmation id on mci_kansas
    
    @Newark
  Scenario: Validation of Newark property hourly parking
   Given User landing on the Parkroll homepage and enter location(Newark)
    When User enter arrive after and exit before date on Newark
    And User click on Newark book now button
    And User validate property details and click book now button on Newark
    Then User validate parking time and select parking type, then click proceed to checkout button(Newark)
    And User enter checkout details and card details on Newark
    And User click pay button on Newark
    And User get Reservation confirmation id on Newark
    
    @Enfield
  Scenario: Validation of Enfield property hourly parking
   Given User landing on the Parkroll homepage and enter location(Enfield)
    When User enter arrive after and exit before date on Enfield
    And User click on Enfield book now button
    And User validate property details and click book now button on Enfield
    Then User validate parking time and select parking type, then click proceed to checkout button(Enfield)
    And User enter checkout details and card details on Enfield
    And User click pay button on Enfield
    And User get Reservation confirmation id on Enfield
    
    @WestSpringfield
  Scenario: Validation of WestSpringfield property hourly parking
   Given User landing on the Parkroll homepage and enter location(WestSpringfield)
    When User enter arrive after and exit before date on WestSpringfield
    And User click on WestSpringfield book now button
    And User validate property details and click book now button on EnfWestSpringfieldield
    Then User validate parking time and select parking type, then click proceed to checkout button(WestSpringfield)
    And User enter checkout details and card details on WestSpringfield
    And User click pay button on WestSpringfield
    And User get Reservation confirmation id on WestSpringfield
    
    @Visalia
  Scenario: Validation of Visalia property hourly parking
   Given User landing on the Parkroll homepage and enter location(Visalia)
    When User enter arrive after and exit before date on Visalia
    And User click on Visalia book now button
    And User validate property details and click book now button on Visalia
    Then User validate parking time and select parking type, then click proceed to checkout button(Visalia)
    And User enter checkout details and card details on Visalia
    And User click pay button on Visalia
    And User get Reservation confirmation id on Visalia
    
    
    
    
    
    
    