package com.stepDefinitions;

import com.pages.DashboardPage;
import com.utils.DriverManager;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DashboardSteps {

    DashboardPage dashboard = new DashboardPage(DriverManager.getDriver());

    @When("user verifies all dashboard menus")
    public void user_verifies_all_dashboard_menus() {

        dashboard.verifyAllMenus();

    }

    @Then("user logs out successfully")
    public void user_logs_out_successfully() {

        dashboard.logout();

    }

}