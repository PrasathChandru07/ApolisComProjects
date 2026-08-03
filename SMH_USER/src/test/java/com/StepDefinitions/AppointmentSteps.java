package com.StepDefinitions;

import java.util.List;

import org.testng.Assert;

import com.Pages.AppointmentPage;
import com.Utils.ConfigReader;
import com.Utils.DriverManager;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AppointmentSteps {

	AppointmentPage appointmentPage = new AppointmentPage(DriverManager.getDriver());

	@Given("user is on Appointment page")
	public void user_is_on_appointment_page() {

		DriverManager.getDriver().get(ConfigReader.getProperty("url"));
		DriverManager.getDriver().manage().window().maximize();

		appointmentPage.clickAppointmentMenu();

		Assert.assertTrue(DriverManager.getDriver().getCurrentUrl().contains("appointment"),
				"Appointment page is not displayed");
	}

	@When("user selects specialist {string}")
	public void user_selects_specialist(String specialist) {
		appointmentPage.selectSpecialist(specialist);
	}

	@When("user selects doctor {string}")
	public void user_selects_doctor(String doctor) {
		appointmentPage.selectDoctor(doctor);
	}

	@When("user selects shift {string}")
	public void user_selects_shift(String shift) {
		appointmentPage.selectShift(shift);
	}

	@When("user selects appointment date {string}")
	public void user_selects_appointment_date(String date) {
		appointmentPage.selectDate(date);
	}

	@When("user selects time slot {string}")
	public void user_selects_time_slot(String slot) {
		appointmentPage.selectTime(slot);
	}

	@When("user enters appointment message")
	public void user_enters_appointment_message(DataTable dataTable) {

		List<String> messages = dataTable.asList(String.class);

		StringBuilder finalMessage = new StringBuilder();

		for (String msg : messages) {
			finalMessage.append(msg).append("\n");
		}

		appointmentPage.enterMessage(finalMessage.toString().trim());
	}

	@When("user enters alternate address {string}")
	public void user_enters_alternate_address(String address) {

		appointmentPage.enterAlternateAddress(address);
	}

	@When("user clicks Book Appointment button")
	public void user_clicks_book_appointment_button() throws InterruptedException {

		appointmentPage.clickBookAppointment();
	}

	@When("user enters patient details {string} {string} {string}")
	public void user_enters_patient_details(String name, String email, String phone) {

		appointmentPage.patientDetails(name, email, phone );
	}

	@When("user clicks Book Appointment button on completed page")
	public void user_clicks_Book_Appointment_button_on_completed_page() throws InterruptedException {

		appointmentPage.clickCompletepageBookAppointmentBtn();
	}

	@Then("appointment should be booked successfully")
	public void appointment_should_be_booked_successfully() {

		String actual = appointmentPage.getSuccessMessage();

		Assert.assertFalse(actual.isEmpty(), "Appointment booking failed");

		System.out.println("Appointment Booked Successfully");
		System.out.println(actual);
	}
}