@blog @staticPage
Feature: Ocean skin and vein Blog module

  Scenario: Verify blog page of ocean skin and vein 
    Given User enter blog page 
    And User click Explore a Non-Surgical Option post
    When User like the Explore a Non-Surgical Option post
    And User should enter name 
    And User should enter email id
    Then User should enter a comment 
    And User post a comment in Explore a Non-Surgical Option
    Then User get Your comment has been sent successfully message

    
  