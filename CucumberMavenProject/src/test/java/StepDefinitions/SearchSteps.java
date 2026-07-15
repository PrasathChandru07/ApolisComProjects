package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchSteps {

	@Given("Search field should be present on the Way2Automation website")
	public void search_field_should_be_present_on_the_way2automation_website() {
		
		System.out.println("Step 1: I land on search page");
	}

	@When("I search for a course {string} have price {int}")
	public void i_search_for_a_course_have_price(String courseName, Integer price) {
		
		System.out.println("Stpe 2: Search the course with name: " + courseName + " price: " + price );
		
	}

	@Then("Course {string} should be displayed")
	public void course_should_be_displayed(String courseName) {
		
		System.out.println("Step 3: course" + courseName + " is displayed");
		
	}

}
