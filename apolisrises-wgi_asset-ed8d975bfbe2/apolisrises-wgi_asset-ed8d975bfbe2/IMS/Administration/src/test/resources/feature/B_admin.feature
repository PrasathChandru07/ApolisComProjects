@users @reg
Feature: Administration

  Scenario: Users page
  
    Given Navigate to admin users page
    When User click on add button 
    Then User added successfully message displayed
    Then User Search the add user
    And User click on edit option
    And User edit the fields
    And User click on submit button
    Then User updated successfully message displayed
    Then User click on reset password
    Then User password reseted successfully
    Then User click on Export option