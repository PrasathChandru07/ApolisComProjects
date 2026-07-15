package org.stepDef;

import org.baseclass.Baseclass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.pom.Casepack;
import org.pom.Category;
import org.pom.Department;
import org.pom.GLCode;
import org.pom.LoginPage;
import org.pom.Storetype;
import org.pom.Subcategory;
import org.pom.Vendor;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class StepDef extends Baseclass {
	
	
	LoginPage lp;
	Category cp;
	Subcategory sp;
	Department dp;
	Storetype st;
	GLCode gp;
	Casepack ck;
	Vendor vp;

	
	
	
	@Given("User launchs the browser")
	public void user_launch_the_browser() throws Exception {

		browserLaunch("chrome");

		launchURL("http://apolisworks.com/wgiassettest/login");
	}

	@When("User open WGIasset  URL")
	public void user_open_wg_iasset_url() throws Exception {

	}

	@When("User login to the application")
	public void login() throws Exception {
		lp = new LoginPage(driver);
		lp.verifyLogin();

	}
	
	//Category
	
	@Given("Navigate to IMS Category page")
	public void navigate_to_ims_category_page() throws Exception {
	  
		cp = new Category(driver);

		cp.navigate_to_ImsCategory();
		
	}
	@When("User click on add button")
	public void user_click_on_add_button() throws Exception {
	  
		cp.Add_Category();
	    
	}
	
	@Then("Category added successfully message displayed")
	public void category_added_successfully_message_displayed() throws Exception {
		
		cp.verify_addcategory_successmsg();
	}
	
	@Then("User Search the add category")
	public void user_search_the_add_category() throws Exception {
	    
		cp = new Category(driver);
//		cp.navigate_to_ImsCategory();
		cp.search_Add_Category();
	}
	
	
	@Then("User click on edit option")
	public void user_click_on_edit_option() throws Exception {
	  
		cp.edit_Option();
	}
	@Then("User edit the fields")
	public void user_edit_the_fields() throws Exception {
	  
		cp.edit_the_fields();
	    
	}
	@Then("User click on submit button")
	public void user_click_on_submit_button() throws Exception {
	  
		cp.submit_Btn();
	    
	}
	@Then("Category updated successfully message displayed")
	public void category_updated_successfully_message_displayed() {
	    
		cp.updated_Successfully_Message();
	}

	//Subcategory
	
	@Given("User navigate to Subcategory page")
	public void user_navigate_to_subcategory_page() throws Exception {
	   
		sp = new Subcategory(driver);
		
		sp.navigate_to_subcategory();
	}
	
	
	@When("User click on add button in Sub category")
	public void user_click_on_add_button_in_sub_category() throws Exception {
	  
		sp.Add_SubCategory();
	    
	}
	@When("User give the mandatory fields in Sub category")
	public void user_give_the_mandatory_fields_in_sub_category() throws Exception {
	  
	    sp.give_the_mandatory_fields();
	}
	@When("Click on submit button in Sub category")
	public void click_on_submit_button_in_sub_category() throws Exception {
	  
		sp.click_on_submit_button();
	    
	}
	@Then("Sub category added successfully message is displayed")
	public void sub_category_added_successfully_message_is_displayed() {
	  
		sp.Sub_category_added_successfully_message();
	}
	@Then("User Search the Sub category")
	public void user_search_the_sub_category() throws Exception {
		
		sp.search_the_sub_category();
	    
	}
	@Then("User click on edit option in Sub category")
	public void user_click_on_edit_option_in_sub_category() throws Exception {
	  
		sp.click_on_edit_option_in_sub_category();
	    
	}
	@Then("User edit the fields in Sub category")
	public void user_edit_the_fields_in_sub_category() throws Exception {
	  
		sp.edit_the_fields_in_sub_category();
	    
	}
	@Then("User click on submit button in Sub category page")
	public void user_click_on_submit_button_in_sub_category_page() throws Exception {
	  
		sp.submit_button_in_sub_category_page();
	}
	@Then("Sub category updated successfully message is displayed")
	public void sub_category_updated_successfully_message_is_displayed() {
	  
		sp.sub_category_updated_successfully_message();
	}
	@Then("User click on Filter button in Sub category")
	public void user_click_on_filter_button_in_sub_category() throws Exception {
		
		sp.click_on_filter_button();
	    
	}
	@Then("User give the required details in Sub category")
	public void user_give_the_required_details_in_sub_category() throws Exception {
	  
		sp.give_the_required_details_in_sub_category();
	    
	}
	@Then("User click on Clear filter in Sub category")
	public void user_click_on_clear_filter_in_sub_category() throws Exception {
	  
	    
		sp.clear_filter_in_sub_category();
	}
	
	
	@Given("User is click on Department page")
	public void user_is_click_on_department_page() throws Exception {
	  
		dp = new Department(driver);
		
		dp.click_on_department();
		
	    
	}
	@When("User enters to Department page click on add button")
	public void user_enters_to_department_page_click_on_add_button() throws Exception {
	  
	    dp.enters_to_department_page_click_on_add_button();
	}
	@When("User give the mandatory fields")
	public void user_give_the_mandatory_fields() throws Exception {
	  
	    dp.give_the_mandatory_fields();
	}
	@When("Click on submit button")
	public void click_on_submit_button() throws Exception {
		
	  dp.click_on_submit_button();
	    
	}
	@Then("Department added successfully message is displayed")
	public void department_added_successfully_message_is_displayed() throws Exception {
	  
		dp.department_added_successfully_message_is_displayed();
	    
	}
	@Then("User Search the Department")
	public void user_search_the_department() throws Exception {
	  
		dp.search_the_department();
	    
	}
	@Then("Department updated successfully message is displayed")
	public void department_updated_successfully_message_is_displayed() throws Exception {
	  
		dp.Department_updated_successfully_message_is_displayed(); 
	    
	}


	@Given("User is click on Storetype page")
	public void user_is_click_on_storetype_page() throws Exception {
	  
	    
		st = new Storetype(driver);
		st.store_type_Page();
		
	}
	@When("User click add button")
	public void user_click_add_button() throws Exception {
	  
		st.click_Add_Button();
	    
	}
	@When("User give the all the details")
	public void user_give_the_all_the_details() throws Exception {
	  
		st.give_All_The_Details();
	}
	@When("Click on the submit button")
	public void click_on_the_submit_button() throws Exception {
		
		st.submit();
	    
	}
	@Then("Storetype added successfully msg is displayed")
	public void storetype_added_successfully_msg_is_displayed() {
	  
		st.Storetype_added_Successfully_Msg_Displayed();
	}
	@Then("User Search the added Storetype")
	public void user_search_the_added_storetype() throws Exception {
	  
		st = new Storetype(driver);
		st.search_Added_Storetype();
	    
	}
	@Then("User click on edit options")
	public void user_click_on_edit_options() throws Exception {
	  
	  
		st.edit_Options();
	}
	@Then("User edit the details")
	public void user_edit_the_details() throws Exception {
		
		st.edit_The_Detail();
	    
	}
	@Then("Storetype updated successfully message is displayed")
	public void storetype_updated_successfully_message_is_displayed() {
	  
		st.Storetype_Updated_Successfully_Message();
	}
	
	
	@Given("User navigate to GLCode page")
	public void user_navigate_to_gl_code_page() throws Exception {
	  
		gp = new GLCode(driver);
		gp.navigate_to_Glcode();
	    
	}
	@When("User click add btn")
	public void user_click_add_btn() throws Exception {
	  
		gp.click_Add_Btn();
	    
	}
	@When("User give mandatory fields")
	public void user_give_mandatory_fields() throws Exception {
	  
		gp.enter_Mandatory_Fields();
	    
	}
	@When("Click submit button")
	public void click_submit_button() throws Exception {
	  
		gp.submit_Button();
	    
	}
	@Then("GLCode added successfully message is displayed")
	public void gl_code_added_successfully_message_is_displayed() {
		
		gp.glcode_Added_Successfully_Message();
	    
	}
	@Then("User Search the GLCode")
	public void user_search_the_gl_code() throws Exception {
	  
		gp.search_the_Glcode();
	}
	@Then("User click edit option")
	public void user_click_edit_option() throws Exception {
	  
		gp.edit_Option();
	    
	}
	@Then("User edit all the fields")
	public void user_edit_all_the_fields() throws Exception {
		gp.edit_All_The_Fields();
	    
	}
	@Then("User click submit btn")
	public void user_click_submit_btn() throws Exception {
	  
		gp.submit_Btn();
	}
	@Then("GLCode updated successfully message is displayed")
	public void gl_code_updated_successfully_message_is_displayed() {
	  
		gp.Glcode_Updated_Successfully_Message();
	    
	}
	
	
	
	@Given("User navigate to Casepack page")
	public void user_navigate_to_casepack_page() throws Exception {
		
	  ck = new Casepack(driver);
	  ck.navigate_to_Casepack();
	    
	}
	@When("User click on add button in Casepack Page")
	public void user_click_on_add_button_in_casepack_page() throws Exception {
	  
		ck.add_button_in_Casepack_page();
	    
	}
	@When("User give the mandatory fields in Casepack Page")
	public void user_give_the_mandatory_fields_in_casepack_page() throws Exception {
	  
		ck.fill_mandatory_fields_in_casepack_page();
	}
	@When("Click on submit button in Casepack Page")
	public void click_on_submit_button_in_casepack_page() throws Exception {
	  
		ck.click_on_submit_button();
	    
	}
	@Then("Casepack added successfully message is displayed")
	public void casepack_added_successfully_message_is_displayed() {
	  
		ck.Casepack_added_successfully_message();
	    
	}
	@Then("User Search the Casepack")
	public void user_search_the_casepack() throws Exception {
	  
		ck.user_search_the_Casepack(); 
	}
	@Then("User click on edit option in Casepack Page")
	public void user_click_on_edit_option_in_casepack_page() throws Exception {
	  
		ck.click_on_edit_option();
	    
	}
	@Then("User edit the fields in Casepack Page")
	public void user_edit_the_fields_in_casepack_page() throws Exception  {
		
		ck.edit_the_fields_in_Casepack_page();
	    
	}
	@Then("User click submit button in Casepack Page")
	public void user_click_submit_button_in_casepack_page() throws Exception {
	  
		ck.click_submit_button();
	}
	@Then("Casepack updated successfully message is displayed")
	public void casepack_updated_successfully_message_is_displayed() {
	  
		ck.casepack_updated_successfully_message();
	}


	@Given("User navigate to Vendor page")
	public void user_navigate_to_vendor_page() throws Exception {
	  
		vp = new Vendor(driver);

		vp.navigate_to_vendor_page();
	    
	}
	@When("User click on add button Vendor page")
	public void user_click_on_add_button_vendor_page() throws Exception {
	  
		vp.click_on_add_button();
	    
	}
	@When("User enter the mandatory fields Vendor page")
	public void user_enter_the_mandatory_fields_vendor_page() throws Exception {
	  
		vp.enter_the_mandatory_fields_vendor_page();
	}
	@When("Click on submit button Vendor page")
	public void click_on_submit_button_vendor_page() throws Exception {
	  
		vp.submit_button_vendor_page();
	    
	}
	@Then("Vendor added successfully message is displayed")
	public void vendor_added_successfully_message_is_displayed() {
	  

		vp.vendor_added_successfully_message();
	}
	@Then("User Search the Vendor")
	public void user_search_the_vendor() throws Exception {
	  
		vp.search_the_vendor();
	}
	@Then("User click on edit option Vendor page")
	public void user_click_on_edit_option_vendor_page() throws Exception {
	  
		vp.edit_option_vendor_page();
	}
	@Then("User edit the fields Vendor page")
	public void user_edit_the_fields_vendor_page() throws Exception {
	  
		vp.edit_the_fields_vendor_page();
	    
	}
	@Then("User click on submit button Vendor page")
	public void user_click_on_submit_button_vendor_page() throws Exception {
		
		vp.click_on_submit_button_vendor_page();
	    
	}
	@Then("Vendor updated successfully message is displayed")
	public void vendor_updated_successfully_message_is_displayed() {
	  
		vp.vendors_updated_successfully_message();
	    
	}
	
	
	
	
	

}

