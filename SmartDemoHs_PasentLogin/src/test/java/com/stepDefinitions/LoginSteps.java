package com.stepDefinitions;

import com.pages.LoginPage;
import com.utils.ConfigReader;
import com.utils.DriverManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class LoginSteps {

	LoginPage login = new LoginPage(DriverManager.getDriver());

	@Given("user is on Smarthospital Login page")
	public void user_is_on_smarthospital_login_page() {

		login.openWebsite();

	}

	@When("user enters username")
	public void user_enters_username(String username) {

		login.enterUsername(ConfigReader.getProperty(username));
	}

	@When("user enters password")
	public void user_enters_password(String password) {

		login.enterPassword(ConfigReader.getProperty(password));
	}

	@When("user click on sign-in button")
	public void user_click_on_sign_in_button() {

		login.clickLogin();
	}

	@Then("user navigate to dashboadr page")
	public void user_navigate_to_dashboadr_page() {

		String actualTitle = DriverManager.getDriver().getTitle();

		Assert.assertTrue(actualTitle.contains("Smart"));
	}
	
	@Given("user is logged into Smart Hospital")
    public void user_is_logged_into_smart_hospital() {

        login.openWebsite();
        login.enterUsername(ConfigReader.getProperty("username"));
        login.enterPassword(ConfigReader.getProperty("password"));
        login.clickLogin();
    }
}