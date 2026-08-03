package com.StepDefinitions;

import org.junit.Assert;

import com.Base.Hooks;
import com.Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	

	LoginPage login = new LoginPage(Hooks.driver);

    @Given("User is on Patient Login Page")
    public void user_is_on_patient_login_page() {

        Assert.assertTrue(Hooks.driver.getTitle().contains("Smart Hospital"));
    }

    @When("User enters username {string}")
    public void user_enters_username(String username) {

        login.enterUsername(username);
    }

    @When("User enters password {string}")
    public void user_enters_password(String password) {

        login.enterPassword(password);
    }

    @When("User clicks Login button")
    public void user_clicks_login_button() {

        login.clickLogin();
    }

    @Then("User should login successfully")
    public void user_should_login_successfully() {

        String currentUrl = Hooks.driver.getCurrentUrl();

        Assert.assertFalse(currentUrl.contains("userlogin"));
    }



}
