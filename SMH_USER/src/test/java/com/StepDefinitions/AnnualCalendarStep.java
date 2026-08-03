package com.StepDefinitions;



import static org.testng.Assert.assertTrue;

import com.Pages.AnnualCalendarPage;
import com.Utils.ConfigReader;
import com.Utils.DriverManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AnnualCalendarStep {

	AnnualCalendarPage annualcalendar = new AnnualCalendarPage(DriverManager.getDriver());

	@Given("user opens Smart hospital HomePage")
	public void user_opens_smart_hospital_home_page() {
		
		DriverManager.getDriver().get(ConfigReader.getProperty("url"));
		DriverManager.getDriver().manage().window().maximize();

	}

	@When("user click Annual Calendar Menu")
	public void user_click_annual_calendar_menu() {
		
		annualcalendar.clickAnnualCalendar();
	}

	@Then("Annual Calendar page should be open")
	public void annual_calendar_page_should_be_open() {
		
		assertTrue(annualcalendar.isAnnualCalendarPageDisplayed(),"Annual Calendar page is not Displayed");

	}

}
