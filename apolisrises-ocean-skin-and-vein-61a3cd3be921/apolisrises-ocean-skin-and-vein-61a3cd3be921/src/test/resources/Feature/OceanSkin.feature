@staticPage
Feature: Automation Script for Ocean Skin and Vein
@homepage 
  Scenario: Verify ocean skin and vein meet our team module
    Given User launch the browser
    When User click on meet our team button
    And User read meet our team paragraph
    And User click on DIVYA SHOKEEN read more button
    Then User read DIVYA SHOKEEN paragraph
    And User come back again meet our team1
    And User click RAJ KHALSA read more button
    Then User read RAJ KHALSA paragraph
    Then User come back again meet our team2
    Then User click NIKKI TANG MD read more button
    And User read NIKKI TANG MD paragraph
    Then User come back meet our team3
    And User click ANH-DAO LE read more button
    Then User read ANH-DAO LE paragraph
    Then User come back meet our team4
    And User click RITA BALYAN read more button
    Then User read RITA BALYAN paragraph
    Then User come back meet out team5
    And User click MELISSA MAURER read more button
    Then User read MELISSA MAURER paragraph
    Then User come back meet out team6
    And User click ISABEL NGUYEN read more button
    Then User read ISABEL NGUYEN paragraph
    Then User come back meet out team7
    And User click STEFANI CORTRIGHT read more button
    Then User read STEFANI CORTRIGHT paragraph
    Then User come back meet out team8
  
@Medical 
Scenario: Verify Ocean skin and vein Medical module
		Given User click Medical button
		When User read medical paragraph
		Then User click ACNE button
		Then User read ACNE paragraph
		Then User come back medical page
		Then User click ALLERGIES button
		Then User read ALLERGIES paragraph
		Then User come back medical page1
		Then User click ECZEMA button
		Then User read ECZEMA paragraph
		Then User come back medical page2
		Then User click MELASMA button
		Then User read MELASMA paragraph
		Then User come back medical page3 
		Then User click RASHES button
		Then User read RASHES paragraph
		Then User come back medical page4
		Then User click RHINOPHYMA button
		Then User read RHINOPHYMA paragraph
		Then User come back medical page5
		Then User click ROSACEA button
		Then User read ROSACEA paragraph
		Then User come back medical page6
		Then User click SKIN CANCER button
		Then User read SKIN CANCER paragraph
		Then User come back medical page7
		Then User click SKIN GROWTH button
		Then User read SKIN GROWTH paragraph 
		Then User click Skin Tags button
		Then User read Skin Tags paragraph
		Then User come back skin growth page
		Then User click ANGIOMAS button
		Then User read ANGIOMAS paragraph and back to skin growth page
		Then User click CYSTS button
		Then User read CYSTS paragraph and back to skin growth page
		Then User click Fatty Tumors / Lipomas button 
		Then User read Fatty Tumors / Lipomas paragraph and back to skin growth page
		Then User click Moles button
		Then User read Moles paragraph and come back to skin growth page
		Then User click Keloids button
		Then User read Keloids paragraph and come back to skin growth page
		Then User click Seborrheic Keratosis button
		Then User read Seborrheic Keratosis paragraph and come back to skin growth page
		Then User come back medical page
		Then User click SKIN INFECTIONS button
		Then User read SKIN INFECTIONS paragraph and come back medical page
		Then User click PSORIASIS button
		Then User read PSORIASIS paragraph and come back medical page
		Then User click PEDIATRIC DERMATOLOGY button
		Then User read PEDIATRIC DERMATOLOGY paragraph and come back medical page
		
@Surgical 
Scenario: Verify Ocean skin and vein surgical module
		Given User click surgical page
		When User read surgical paragraph and come back to surgical page
		Then User click TYPES OF SKIN CANCER button
		Then User read skin cancer paragraph and come back to surgical page
		Then User click EXCISIONS button
		Then User read EXCISIONS paragraph and come back to surgical page
		Then User click MOHS SURGERY button
		Then User read MOHS SURGERY paragraph and come back to surgical page
		Then User click SUPERFICIAL RADIATION SURGERY button
		Then User read SUPERFICIAL RADIATION SURGERY paragraph
		
@VeinClinic 
Scenario: Verify Vein Clinic module of Ocean skin and vein 
		Given User click Vein Clinic button
		Then User read about Vein Clinic and read treatments details

@Cosmetic 
Scenario: Verify Ocean skin and vein Cosmetic module
		Given User click Cosmetic button
		When User click ACNE COSMETIC button
		Then User read ACNE paragraph and come back to cosmetic page
		Then User click ACNE SCARS button
		Then User read ACNE SCARS paragraph and come back to cosmetic page
		Then User click AGING HANDS button
		Then User read AGING HANDS paragraph and come back to cosmetic page
		Then User click CELLULITE button
		Then User read CELLULITE paragraph and come back to cosmetic page
		Then User click DARK CIRCLES button
		Then User read DARK CIRCLES paragraph and come back to cosmetic page
		Then User click HAIR LOSS button
		Then User read HAIR LOSS paragraph and come back to cosmetic page
		Then User click LIPS button
		Then User read LIPS paragraph and come back to cosmetic page
		Then User click NECK SCULPT button
		Then User read NECK SCULPT paragraph and come back to cosmetic page
		Then User click PORE SIZE button
		Then User read PORE SIZE paragraph and come back to cosmetic page
		Then User click SKIN TAGS in cosmetic button
		Then User read SKIN TAGS paragraph and come back to cosmetic page
		Then User click UNEVEN TONE button
		Then User read UNEVEN TONE paragraph and come back to cosmetic page
		Then User click VOLUME LOSS button
		Then User read VOLUME LOSS paragraph and come back to cosmetic page
		Then User click WRINKLES button
		Then User read WRINKLES paragraph and come back to cosmetic page
		Then User read Cosmetics our services paragraph
		
@SPA 
Scenario: Verify Ocean skin and vein SPA module		
		Given User click SPA button
		When User read spa paragraph
		Then User click ACNE spa button
		Then User read acne content and back to spa page
		Then User click Rejuvenating / Anti-Aging button
		Then User read Rejuvenating / Anti-Aging content and back to spa page
		Then User click Rosacea spa button
		Then User read Rosacea content and back to spa page
		Then User click Classic Skincare spa button
		Then User read Classic Skincare content
		
@Resource 
Scenario: Verify Ocean skin and vein Resource module			
		Given User click Resource button
		When User read all content in resource page
		Then User click Pre and Post Procedure Care Information button



