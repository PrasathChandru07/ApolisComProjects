package com.stepDefinitions;

import com.pages.LoginPage;
import com.utils.DriverFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class LoginSteps {

	LoginPage login = new LoginPage(DriverFactory.getDriver());

	@Given("user is on Smarthospital Login page")
	public void user_is_on_smarthospital_login_page() {

		login.openWebsite();
	}

	@When("user enters username {string}")
	public void user_enters_username(String username) {
		
		login.enterUsername(username);
	}

	@When("user enters password {string}")
	public void user_enters_password(String password) {
		
		login.enterPassword(password);
	}

	@When("user click on sign-in button")
	public void user_click_on_sign_in_button() {

		login.clickLogin();
	}

	@Then("user navigate to dashboadr page")
	public void user_navigate_to_dashboadr_page() {

		String actualTitle = DriverFactory.getDriver().getTitle();

		Assert.assertTrue(actualTitle.contains("Smart"));
	}

}
