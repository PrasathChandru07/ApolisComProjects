package StepDefinitions;
import java.util.List;
import java.util.Map;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class UserRegStepDef {
	
	@Given("User is on registration page")
	public void user_is_on_registration_page() {
	    System.out.println("User is on registration page");
	}

	@When("user enters following user details")
	public void user_enters_following_user_details(DataTable dataTable) {
	    
		List<List<String>> userList =  dataTable.asLists(String.class);
		for(List<String> li : userList) {
			System.out.println(li);
		}
	}
	
	@When("user enters following user details having columns")
	public void user_enters_following_user_details_having_columns(DataTable dataTable) {
		
		List<Map<String, String>> userList = dataTable.asMaps(String.class, String.class);
		System.out.println(userList);
		System.out.println(userList.get(0));
	}

	@Then("user registration should be successful")
	public void user_registration_should_be_successful() {
	    
		System.out.println("User registration successful");
	}

}
