@reg
Feature: IMS

  Scenario: Category page
  
    Given Navigate to IMS Category page
    When User click on add button 
    Then Category added successfully message displayed
    Then User Search the add category
    And User click on edit option
    And User edit the fields
    And User click on submit button
    Then Category updated successfully message displayed
   