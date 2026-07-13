package org.stepDef;

import org.baseclass.BaseClass;
//import org.stepdef.Exception;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.pageObjects.LoginPage;
import org.pageObjects.PreventiveMaintenacesteps;


import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends BaseClass {
	LoginPage lp;
	PreventiveMaintenacesteps sp;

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
		lp=new LoginPage(driver);
		lp.verifyLogin();

	}


	public static String Status_Name="Status"+randomNumber();
	public static String Subdivision_Name="Subdivision"+randomNumber();
	public static String Program_CL_Name="ProgramCL"+randomNumber();
	public static final String Uploadpath =System.getProperty("user.dir") + "\\src\\test\\java\\Upload_Files\\";
	public static final String DownloadPath="C:\\Users\\Cherukuri\\Downloads\\";

	@When("User click on status") 
	public void Status() throws Exception {
		System.out.println(Status_Name);
		System.out.println(Subdivision_Name);
		System.out.println(Program_CL_Name);
		sp = new PreventiveMaintenacesteps(driver); 
		
	}
	
	@Then("User Navigate to PM status")
	public void user_navigate_to_pm_status() throws Exception {
	    
		sp.navigate_to_pm_status();
	    
	}
	@Then("User click on add status")
	public void user_click_on_add_status() throws Exception {
	    
		sp.add_status(); 
	    
	}
	@Then("User enter the mandatory fields")
	public void user_enter_the_mandatory_fields() throws Exception {
	    
		sp.mandatory_fields(Status_Name);
	    
	}
	@Then("User verify add status success message")
	public void user_verify_add_status_success_message() throws Exception {
	    
		sp.verify_addstatus_successmsg();
	    
	}
	@Then("User edit the pm status values")
	public void user_edit_the_pm_status_values() throws Exception {
	    
		sp.edit_pmstatus_values(Status_Name);
	    
	}
	@Then("User verify edit status success message")
	public void user_verify_edit_status_success_message() throws Exception {
	    
		sp.verify_Editstatus_successmsg();
	    
	}
	@Then("User verify status pmvalues")
	public void user_verify_status_pmvalues() throws Exception {
	    
		sp.verify_status_pmvalues(Status_Name);
	    
	}
	
	
	
	@Given("User click on Subdivision")
	public void user_click_on_subdivision() throws Exception {
	    sp = new PreventiveMaintenacesteps(driver);
		
		sp.navigate_to_pm_subdivision();
	    
	}
	@Then("User click on add subdivision")
	public void user_click_on_add_subdivision() throws Exception {
	    
		sp.add_subdivision(Subdivision_Name);
	    
	}
	@Then("User verify add subdivision successmsg")
	public void user_verify_add_subdivision_successmsg() throws Exception {
	    
		sp.verify_addsubdivision_successmsg();
	    
	}
	@Then("User edit pmsubdivision values")
	public void user_edit_pmsubdivision_values() throws Exception {
	    
		sp.edit_pmsubdivision_values(Subdivision_Name);
		
	}
	@Then("User verify editsubdivision successmsg")
	public void user_verify_editsubdivision_successmsg() throws Exception {
	    
		sp.verify_Editsubdivision_successmsg();
		
	}
	@Then("User verify subdivision pmvalues")
	public void user_verify_subdivision_pmvalues() throws Exception {
	    
		sp.verify_subdivision_pmvalues(Subdivision_Name);
	    
	}

	


	@Given("User click on PM Program Checklist Page")
	public void user_click_on_pm_program_checklist_page() throws Exception {
	
		sp = new PreventiveMaintenacesteps(driver);
		 
		 sp.navigate_to_pm_programchecklist();
		
	    
	}
	
	@And("User click on add program checklist")
	public void user_click_on_add_program_checklist() throws Exception {
		
		
		sp.add_program_checklist(Program_CL_Name);
	    
	}
	
	@Then("User verify addprogramcl successmsg")
	public void user_verify_addprogramcl_successmsg() throws Exception {
		
		sp.verify_addprogramcl_successmsg();
	    
	}
	
	@Then("User edit pmprogracl values")
	public void user_edit_pmprogracl_values() throws Exception {
		
		sp.edit_pmprogramcl_values(Program_CL_Name);
	    
	}
	
	@Then("User verify editprogracl successmsg")
	public void user_verify_editprogracl_successmsg() throws Exception {
		
		sp.verify_EditProgramCL_successmsg();
	    
	}
	
	@Then("User verify pmcl values")
	public void user_verify_pmcl_values() throws Exception {
		
		sp.verify_pmcl_values(Program_CL_Name);
	    
	}
	
	@Then("User verify pmcl filter")
	public void user_verify_pmcl_filter() throws Exception {
		
		sp.verify_pmcl_filter();
	   
	}
	
	

	@Given("User click on PM Program General Clean Page and navigate to pm program generalclean")
	public void user_click_on_pm_program_general_clean_page_and_navigate_to_pm_program_generalclean() throws Exception {
	    
		sp = new PreventiveMaintenacesteps(driver);
		
		sp.navigate_to_pm_program_generalclean();
	}
	
	@Then("User click on add program generalclean")
	public void user_click_on_add_program_generalclean() throws Exception {
	    
		sp.add_program_generalclean();
	    
	}
	
	@Then("User enter the PM data picker")
	public void user_enter_the_pm_data_picker() throws Exception {
	    
		sp.PM_Data_Picker("2023","APR","16");
	    
	}
	
	@Then("User upload files before")
	public void user_upload_files_before() throws Exception {
		
		sp.upload_files_before("MicrosoftTeams-image (4).png",Uploadpath);  
	    
	}
	
	@Then("User upload files after")
	public void user_upload_files_after() throws Exception {
	    
		sp.upload_files_after ("MicrosoftTeams-image (3).png",Uploadpath);
		
	}
	
	@Then("User select checkbox")
	public void user_select_checkbox() throws Exception {
	    
		sp.select_checkbox("Ceiling");  
		
	}
	
	@Then("User verify save pmpgc successmsg")
	public void user_verify_save_pmpgc_successmsg() throws Exception {
	    
		sp.verify_SavePMPGC_successmsg();
		
	}
	
	@Then("User verify pmgc approvebtn")
	public void user_verify_pmgc_approvebtn() throws Exception {
	  
		sp.Verify_PMGC_ApproveBtn(); 	
	    
	}
	
	@Then("User verify pmgc rejectbtn")
	public void user_verify_pmgc_rejectbtn() throws Exception {
	    
		sp.Verify_PMGC_RejectBtn();
		
	}
	
	@Then("User verify pmgc approve")
	public void user_verify_pmgc_approve() throws Exception {
	   
		sp.Verify_PMGC_Approve();
	    
	}
	
	@Then("User verify pmgc reject")
	public void user_verify_pmgc_reject() throws Exception {
	    
		sp.Verify_PMGC_Reject();
		
	}
	
	@Then("User verify editpmpgc values")
	public void user_verify_editpmpgc_values() throws Exception {
	    
		sp.editPMPGC_values(); 
		
	}
	
	@Then("User verify submitpmpgc successmsg")
	public void user_verify_submitpmpgc_successmsg() throws Exception {
	    
		sp.verify_SubmitPMPGC_successmsg();  
	}
	
	@Then("User validate filter functions")
	public void user_validate_filter_functions() throws Exception {
	    
		sp.validate_filter_func();
	    
	}
	
	@Then("User verify export button")
	public void user_verify_export_button() throws Exception {
	    
		sp.verify_export();
		
	}
	
	@Then("User verify saved filter")
	public void user_verify_saved_filter() throws Exception {
	 
		sp.verify_saved_filter();
	    
	}
	
	@Then("User verify submitted filter")
	public void user_verify_submitted_filter() throws Exception {
	    
		sp.verify_submitted_filter(); 
		
	}
	
	@Then("User verify approved filter")
	public void user_verify_approved_filter() throws Exception {
	    
		sp.verify_approved_filter();
	}
	
	@Then("User verify removed filter")
	public void user_verify_removed_filter() throws Exception {
	    
		sp.verify_Removed_filter();
		
	}
	
	@Then("User verify view attributes")
	public void user_verify_view_attributes() throws Exception {
		sp.verify_view_attributes(); 
		
		
		
	    
	}





	/*
	 * @When("User Navigates Pm Subdivision") public void PM_suvdivision() throws
	 * Exception {
	 * 
	 * sp = new StatusPage(driver); sp.navigate_to_pm_subdivision();
	 * sp.add_subdivision(Subdivision_Name); sp.verify_addsubdivision_successmsg();
	 * sp.edit_pmsubdivision_values(Subdivision_Name);
	 * sp.verify_Editsubdivision_successmsg();
	 * sp.verify_status_pmvalues(Subdivision_Name);
	 * 
	 * }
	 */
//
//	@And("User closes the browser")
//	public void tearDown() {
//		closeBrowser();
//
//	}


//	@And("Click on Login")
//	public void click_on_login() {
//
//		WebElement btnlogin=driver.findElement(By.xpath("//button[@class='mat-focus-indicator form-submit form-field mat-button mat-stroked-button mat-button-base']"));
//		btnlogin.click();
//	}
//	@Then("Page Title should be Dashboard \\/ welcome group")
//	public void page_title_should_be_dashboard_welcome_group() {
//
//	}
}
