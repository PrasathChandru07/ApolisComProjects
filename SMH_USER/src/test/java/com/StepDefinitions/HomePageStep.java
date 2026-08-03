package com.StepDefinitions;

import static org.testng.Assert.assertTrue;

import com.Pages.HomePage;
import com.Utils.ConfigReader;
import com.Utils.DriverManager;
import com.Utils.ExtentTestManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class HomePageStep {

	private HomePage home;

	@Given("User opens Smart Hospital Frontend URL")
	public void user_opens_smart_hospital_frontend_url() {

		DriverManager.getDriver().get(ConfigReader.getProperty("url"));

		if (ConfigReader.getProperty("maximize").equalsIgnoreCase("true")) {
			DriverManager.getDriver().manage().window().maximize();
		}

		home = new HomePage(DriverManager.getDriver());

		ExtentTestManager.getTest().info("Application URL : " + ConfigReader.getProperty("url"));
		ExtentTestManager.getTest().pass("Smart Hospital Frontend launched successfully.");
	}

	@Then("Verify Hospital Logo is displayed")
	public void verify_hospital_logo_is_displayed() {

		assertTrue(home.isLogoDisplayed(), "Hospital Logo is not displayed");

		ExtentTestManager.getTest().pass("Hospital Logo is displayed.");
	}

	@Then("Verify Navigation Menu is displayed")
	public void verify_navigation_menu_is_displayed() {

		assertTrue(home.isNavigationMenuDisplayed(), "Navigation Menu is not displayed");

		ExtentTestManager.getTest().pass("Navigation Menu is displayed.");
	}

	@Then("Verify Banner is displayed")
	public void verify_banner_is_displayed() {

		assertTrue(home.isBannerDisplayed(), "Banner is not displayed");

		ExtentTestManager.getTest().pass("Banner is displayed.");
	}

	@Then("Verify Our Location is displayed")
	public void verify_our_location_is_displayed() {

		assertTrue(home.isOurLocationDisplayed(), "Our Location section is not displayed");

		ExtentTestManager.getTest().pass("Our Location section is displayed.");
	}

	@Then("Verify Footer is displayed")
	public void verify_footer_is_displayed() {

		assertTrue(home.isFooterDisplayed(), "Footer is not displayed");

		ExtentTestManager.getTest().pass("Footer is displayed.");
	}
}