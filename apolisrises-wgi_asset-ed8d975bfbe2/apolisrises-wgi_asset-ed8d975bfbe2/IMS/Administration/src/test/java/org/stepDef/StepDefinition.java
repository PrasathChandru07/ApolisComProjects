package org.stepDef;

import org.baseclass.BaseClass;
import org.pom.AssetCategories;
import org.pom.AssetStatus;
import org.pom.AssetType;
import org.pom.Locations;
import org.pom.LoginPage;
import org.pom.Manufacturers;
import org.pom.Properties;
import org.pom.Rooms;
import org.pom.ServiceMap;
import org.pom.ServiceVendors;
import org.pom.Vendors;
import org.pom.WNTYVendors;
import org.pom.admin;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends BaseClass {

	LoginPage lp;
	admin ad;
	AssetCategories a;
	AssetType at;
	AssetStatus as;
	ServiceMap s;
	Properties p;
	Locations l;
	Rooms r;
	Vendors v;
	Manufacturers m;
	ServiceVendors sv;
	WNTYVendors w;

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

	@Given("Navigate to admin users page")
	public void navigate_to_admin_users_page() throws Exception {

		ad = new admin(driver);

		ad.navigate_to_AdminUsers();

	}

	@When("User click on add button")
	public void user_click_on_add_button() throws Exception {

		ad.Add_User();

	}

	@Then("User added successfully message displayed")
	public void user_added_successfully_message_displayed() throws Exception {

		ad.verify_adduser_successmsg();
	}

	@Then("User Search the add user")
	public void user_search_the_add_user() throws Exception {

		ad = new admin(driver);
//		ad.navigate_to_AdminUsers();
		ad.search_Add_User();

	}

	@Then("User click on edit option")
	public void user_click_on_edit_option() throws Exception {

		ad.edit_Option();

	}

	@Then("User edit the fields")
	public void user_edit_the_fields() throws Exception {

		ad.edit_the_fields();
	}

	@Then("User click on submit button")
	public void user_click_on_submit_button() throws Exception {

		ad.submit_Btn();
	}

	@Then("User updated successfully message displayed")
	public void user_updated_successfully_message_displayed() throws Exception {

		ad.updated_Successfully_Message();
	}

	@Then("User click on reset password")
	public void user_click_on_reset_password() throws Exception {

		ad.reset_password();
	}

	@Then("User password reseted successfully")
	public void user_password_reseted_successfully() throws Exception {

		ad.password_reseted_successfully();
	}

	@Then("User click on Export option")
	public void user_click_on_export_option() throws Exception {

		ad.export_option();

	}

	@Given("User is click on Roles page")
	public void user_is_click_on_roles_page() throws Exception {

		ad = new admin(driver);

		ad.click_on_Roles_Page();

	}

	@When("User enters to roles page click on add button")
	public void user_enters_to_roles_page_click_on_add_button() throws Exception {

		ad.click_on_Add_Button();

	}

	@When("User give the mandatory fields")
	public void user_give_the_mandatory_fields() throws Exception {

		ad.mandatory_Fields();
	}

	@When("Click on submit button")
	public void click_on_submit_button() throws Exception {

		ad.submit_Button();
	}

	@Then("Role added successfully message is displayed")
	public void role_added_successfully_message_is_displayed() throws Exception {

		ad.role_Added_Successfully_Message();
	}

	@Then("User Search the role")
	public void user_search_the_role() throws Exception {

		ad.search_Role();

	}

	@Then("Role updated successfully message is displayed")
	public void role_updated_successfully_message_is_displayed() throws Exception {
		ad.role_Updated_Successfully_Message();

	}

	@Given("User click on permissions page")
	public void user_click_on_permissions_page() throws Exception {

		ad = new admin(driver);

		ad.permissions_Page();

	}

	@Given("User give the mandatory fields for add permission")
	public void user_give_the_mandatory_fields_for_add_permission() throws Exception {

		ad.mandatory_Fields_Add_Permission();
	}

	@Given("User click submit button")
	public void user_click_submit_button() throws Exception {

		ad.submit_Button_clk();

	}

	@Then("User Permission added successfully message is displayed")
	public void user_permission_added_successfully_message_is_displayed() throws Exception {

		ad.permission_Added_Successfully_Message();
	}

	@Given("User is click on Asset Categories page")
	public void user_is_click_on_asset_categories_page() throws Exception {
		
		a = new AssetCategories(driver);
		a.asset_Categories_Page();
	}

	@When("User click add button")
	public void user_click_add_button() throws Exception {

		a.click_Add_Button();

	}

	@When("User give the all the details")
	public void user_give_the_all_the_details() throws Exception {

		a.give_All_The_Details();

	}

	@When("Click on the submit button")
	public void click_on_the_submit_button() throws Exception {

		a.submit_Button();

	}

	@Then("Category added successfully msg is displayed")
	public void category_added_successfully_msg_is_displayed() throws Exception {
		a.added_Successfully_Msg_Displayed();

	}

	@Then("User Search the added asset category")
	public void user_search_the_added_asset_category() throws Exception {
		a = new AssetCategories(driver);
		a.search_Added_Asset_Category();

	}

	@Then("User click on edit options")
	public void user_click_on_edit_options() throws Exception {

		a.edit_Options();

	}

	@Then("User edit the detail")
	public void user_edit_the_detail() throws Exception {

		a.edit_The_Detail();

	}

	@Then("Category updated successfully message is displayed")
	public void category_updated_successfully_message_is_displayed() throws Exception {

		a.category_Updated_Successfully_Message();

	}

	@Given("User navigate to Asset Type page")
	public void user_navigate_to_asset_type_page() throws Exception {
		browserLaunch("chrome");

		launchURL("http://apolisworks.com/wgiassettest/login");
		
		lp = new LoginPage(driver);
		lp.verifyLogin();
		
		at = new AssetType(driver);
		at.navigate_to_Asset_Type_Page();
	}

	@When("User click add btn")
	public void user_click_add_btn() throws Exception {

		at.click_Add_Btn();

	}

	@When("User give mandatory fields")
	public void user_give_mandatory_fields() throws Exception {

		at.enter_Mandatory_Fields();
	}

	@When("Click submit button")
	public void click_submit_button() throws Exception {

		at.submit_Button();

	}

	@Then("Asset Type added successfully message is displayed")
	public void asset_type_added_successfully_message_is_displayed() throws Exception {

		at.asset_Type_Added_Successfully_Message();

	}

	@Then("User Search the Asset Type")
	public void user_search_the_asset_type() throws Exception {
//		at = new AssetType(driver);

		at.search_the_Asset_Type();

	}

	@Then("User click edit option")
	public void user_click_edit_option() throws Exception {

		at.edit_Option();

	}

	@Then("User edit all the fields")
	public void user_edit_all_the_fields() throws Exception {

		at.edit_All_The_Fields();

	}

	@Then("User click submit btn")
	public void user_click_submit_btn() throws Exception {

		at.submit_Btn();
	}

	@Then("Asset Type updated successfully message is displayed")
	public void asset_type_updated_successfully_message_is_displayed() throws Exception {

		at.asset_Type_Updated_Successfully_Message();

	}

	@Given("User navigate to Asset Status page")
	public void user_navigate_to_asset_status_page() throws Exception {

		as = new AssetStatus(driver);

		as.navigate_To_Asset_Status_Page();

	}

	@When("User click on add button asset status page")
	public void user_click_on_add_button_asset_status_page() throws Exception {
		as.add_button();

	}

	@When("User give the mandatory field sasset status page")
	public void user_give_the_mandatory_field_sasset_status_page() throws Exception {

		as.mandatory_field_sasset_status();
	}

	@When("Click on submit button asset status page")
	public void click_on_submit_button_asset_status_page() throws Exception {

		as.click_on_submit_button();

	}

	@Then("Asset Status added successfully message is displayed")
	public void asset_status_added_successfully_message_is_displayed() throws Exception {

		as.asset_status_added_successfully_message();

	}

	@Then("User Search the Asset Status")
	public void user_search_the_asset_status() throws Exception {

		as.search_the_asset_status();

	}

	@Then("User click on edit option asset status page")
	public void user_click_on_edit_option_asset_status_page() throws Exception {

		as.click_on_edit_option();
	}

	@Then("User edit the fields asset status page")
	public void user_edit_the_fields_asset_status_page() throws Exception {

		as.edit_the_fields_asset_status_page();

	}

	@Then("User click on submit button asset status page")
	public void user_click_on_submit_button_asset_status_page() throws Exception {

		as.click_on_submit_btn();
	}

	@Then("Asset Status updated successfully message is displayed")
	public void asset_status_updated_successfully_message_is_displayed() throws Exception {

		as.asset_status_updated_successfully_message();
	}

	@Given("User navigate to Service Map page")
	public void user_navigate_to_service_map_page() throws Exception {

		s = new ServiceMap(driver);

		s.navigate_to_service_map_page();
	}

	@When("User click on add button in Service Map")
	public void user_click_on_add_button_in_service_map() throws Exception {

		s.click_on_add_button();

	}

	@When("User give the mandatory fields in Service Map")
	public void user_give_the_mandatory_fields_in_service_map() throws Exception {

		s.fill_the_mandatory_fields();

	}

	@When("Click on submit button in Service Map")
	public void click_on_submit_button_in_service_map() throws Exception {

		s.submit_button_in_service_map();

	}

	@Then("Service Map added successfully message is displayed")
	public void service_map_added_successfully_message_is_displayed() throws Exception {

		s.service_map_added_successfully_message();

	}

	@Then("User Search the Service Map")
	public void user_search_the_service_map() throws Exception {
//		s = new ServiceMap(driver);
		s.search_the_service_map();

	}

	@Then("User click on edit option in Service Map")
	public void user_click_on_edit_option_in_service_map() throws Exception {

		s.edit_option_in_service_map();

	}

	@Then("User edit the fields in Service Map")
	public void user_edit_the_fields_in_service_map() throws Exception {

		s.edit_the_fields_in_service_map();

	}

	@Then("User click on submit button in Service Map page")
	public void user_click_on_submit_button_in_service_map_page() throws Exception {

		s.submit_button_in_service_map_page();
	}

	@Then("Service Map updated successfully message is displayed")
	public void service_map_updated_successfully_message_is_displayed() throws Exception {

		s.service_map_updated_successfully_message();
	}

	@Then("User click on Filter button in Service Map")
	public void user_click_on_filter_button_in_service_map() throws Exception {

		s.click_on_filter_button();

	}

	@Then("User give the required details in Service Map")
	public void user_give_the_required_details_in_service_map() throws Exception {

		s.give_the_required_details_in_service_map();
	}

	@Then("User click on Clear filter in Service Map")
	public void user_click_on_clear_filter_in_service_map() throws Exception {

		s.clear_filter_in_service_map();
	}

	@Given("User navigate to Properties page")
	public void user_navigate_to_properties_page() throws Exception {

		browserLaunch("chrome");

		launchURL("http://apolisworks.com/wgiassettest/login");
		
		lp = new LoginPage(driver);
		lp.verifyLogin();
		
		p = new Properties(driver);
		p.navigate_to_properties();
	}

	@When("User click on add button Properties page")
	public void user_click_on_add_button_properties_page() throws Exception {

		p.click_on_add_btn();
	}

	@When("User enter the mandatory fields properties page")
	public void user_enter_the_mandatory_fields_properties_page() throws Exception {

		p.enter_Mandatory_Fields();

	}

	@When("Click on submit button properties page")
	public void click_on_submit_button_properties_page() throws Exception {

		p.submit_Button();
	}

	@Then("Properties added successfully message is displayed")
	public void properties_added_successfully_message_is_displayed() throws Exception {

		p.properties_Added_Successfully_Message();
	}

	@Then("User Search the Properties")
	public void user_search_the_properties() throws Exception {
		// ad=new Administration(driver);

		p.search_the_properties();

	}

	@Then("User click on edit option properties page")
	public void user_click_on_edit_option_properties_page() throws Exception {

		p.edit_Option();
	}

	@Then("User edit the fields properties page")
	public void user_edit_the_fields_properties_page() throws Exception {

		p.edit_The_Fields();
	}

	@Then("User click on submit button properties page")
	public void user_click_on_submit_button_properties_page() throws Exception {

		p.submit_Button();
	}

	@Then("Properties updated successfully message is displayed")
	public void properties_updated_successfully_message_is_displayed() throws Exception {

		p.Properties_Updated_Successfully_Message();
	}

	@Given("User navigate to Locations page")
	public void user_navigate_to_locations_page() throws Exception {

		browserLaunch("chrome");

		launchURL("http://apolisworks.com/wgiassettest/login");
		
		lp = new LoginPage(driver);
		lp.verifyLogin();
		
		l = new Locations(driver);
		l.navigate_to_locations_page();
	}

	@When("User click on add button in Locations Page")
	public void user_click_on_add_button_in_locations_page() throws Exception {

		l.add_button_in_locations_page();
	}

	@When("User give the mandatory fields in Locations Page")
	public void user_give_the_mandatory_fields_in_locations_page() throws Exception {

		l.fill_mandatory_fields_in_locations_page();
	}

	@When("Click on submit button in Locations Page")
	public void click_on_submit_button_in_locations_page() throws Exception {

		l.click_on_submit_button();
	}

	@Then("Locations added successfully message is displayed")
	public void locations_added_successfully_message_is_displayed() throws Exception {

		l.locations_added_successfully_message();
	}

	@Then("User Search the Locations")
	public void user_search_the_locations() throws Exception {

		l.user_search_the_location();
	}

	@Then("User click on edit option in Locations Page")
	public void user_click_on_edit_option_in_locations_page() throws Exception {

		l.click_on_edit_option();

	}

	@Then("User edit the fields in Locations Page")
	public void user_edit_the_fields_in_locations_page() throws Exception {

		l.edit_the_fields_in_locations_page();
	}

	@Then("User click submit button in Locations Page")
	public void user_click_submit_button_in_locations_page() throws Exception {

		l.click_submit_button();
	}

	@Then("Locations updated successfully message is displayed")
	public void locations_updated_successfully_message_is_displayed() throws Exception {

		l.locations_updated_successfully_message();
	}

	@Then("User click on Filter button in Locations Page")
	public void user_click_on_filter_button_in_locations_page() throws Exception {

		l.click_on_filter_button_in_locations_page();
	}

	@Then("User give the required details in Locations Page")
	public void user_give_the_required_details_in_locations_page() throws Exception {

		l.give_the_required_details_in_locations_page();
	}

	@Then("User click on Clear filter in Locations Page")
	public void user_click_on_clear_filter_in_locations_page() throws Exception {

		l.clear_filter_in_locations_page();
	}

	@Given("User navigate to  Rooms page")
	public void user_navigate_to_rooms_page() throws Exception {

		r = new Rooms(driver);
		r.navigate_to_rooms_page();

	}

	@When("User click on add button in rooms page")
	public void user_click_on_add_button_in_rooms_page() throws Exception {

		r.click_on_add_button();

	}

	@When("User give the mandatory fields in rooms page")
	public void user_give_the_mandatory_fields_in_rooms_page() throws Exception {

		r.give_the_mandatory_fields_in_rooms_page();

	}

	@When("Click on submit button in rooms page")
	public void click_on_submit_button_in_rooms_page() throws Exception {

		r.click_on_submit_button();
	}

	@Then("Rooms added successfully message is displayed")
	public void rooms_added_successfully_message_is_displayed() throws Exception {

		r.rooms_added_successfully_message();

	}

	@Then("User Search the  Rooms")
	public void user_search_the_rooms() throws Exception {
		r = new Rooms(driver);
		r.search_the_rooms();
	}

	@Then("User click on edit option in rooms page")
	public void user_click_on_edit_option_in_rooms_page() throws Exception {

		r.edit_option_in_rooms_page();
	}

	@Then("User edit the fields in rooms page")
	public void user_edit_the_fields_in_rooms_page() throws Exception {

		r.edit_the_fields_in_rooms_page();
	}

	@Then("User click on submit button in rooms page")
	public void user_click_on_submit_button_in_rooms_page() throws Exception {

		r.submit_button_in_rooms_page();
	}

	@Then("Rooms updated successfully message is displayed")
	public void rooms_updated_successfully_message_is_displayed() throws Exception {

		r.rooms_updated_successfully_message();

	}

	@Then("User click on Filter button in rooms page")
	public void user_click_on_filter_button_in_rooms_page() throws Exception {

		r.filter_button_in_rooms_page();

	}

	@Then("User give the required details in rooms page")
	public void user_give_the_required_details_in_rooms_page() throws Exception {

		r.give_the_required_details();
	}

	@Then("User click on Clear filter in rooms page")
	public void user_click_on_clear_filter_in_rooms_page() throws Exception {

		r.clear_filter_in_rooms_page();

	}

	
	//Vendors
	
	
	@Given("User navigate to Vendors page")
	public void user_navigate_to_vendors_page() throws Exception {
		
		browserLaunch("chrome");

		launchURL("http://apolisworks.com/wgiassettest/login");
		
		lp = new LoginPage(driver);
		lp.verifyLogin();
		
		v = new Vendors(driver);

		v.navigate_to_vendors_page();
	}

	@When("User click on add button Vendors page")
	public void user_click_on_add_button_vendors_page() throws Exception {
		v.click_on_add_button();

	}

	@When("User enter the mandatory fields Vendors page")
	public void user_enter_the_mandatory_fields_vendors_page() throws Exception {

		v.enter_the_mandatory_fields_vendors_page();

	}

	@When("Click on submit button Vendors page")
	public void click_on_submit_button_vendors_page() throws Exception {
		v.submit_button_vendors_page();

	}

	@Then("Vendors added successfully message is displayed")
	public void vendors_added_successfully_message_is_displayed() throws Exception {

		v.vendors_added_successfully_message();
	}

	@Then("User Search the Vendors")
	public void user_search_the_vendors() throws Exception {

		v.search_the_vendors();

	}

	@Then("User click on edit option Vendors page")
	public void user_click_on_edit_option_vendors_page() throws Exception {

		v.edit_option_vendors_page();

	}

	@Then("User edit the fields Vendors page")
	public void user_edit_the_fields_vendors_page() throws Exception {

		v.edit_the_fields_vendors_page();
	}

	@Then("User click on submit button Vendors page")
	public void user_click_on_submit_button_vendors_page() throws Exception {

		v.click_on_submit_button_vendors_page();
	}

	@Then("Vendors updated successfully message is displayed")
	public void vendors_updated_successfully_message_is_displayed() throws Exception {

		v.vendors_updated_successfully_message();
	}

	@Then("User click on Filter button Vendors page")
	public void user_click_on_filter_button_vendors_page() throws Exception {
		v.filter_button_vendors_page();

	}

	@Then("User give the required details Vendors page")
	public void user_give_the_required_details_vendors_page() throws Exception {

		v.give_the_required_details();
	}

	@Then("User click on Clear filter Vendors page")
	public void user_click_on_clear_filter_vendors_page() throws Exception {

		v.click_on_clear_filter_vendors_page();

	}
	
	
	// Manufacturers

		@Given("User navigate to Manufacturers page")
		public void user_navigate_to_manufacturers_page() throws Exception {

			m = new Manufacturers(driver);

			m.navigate_to_manufacturers();

		}

		@When("User click on add button Manufacturers page")
		public void user_click_on_add_button_manufacturers_page() throws Exception {

			m.click_on_add_btn();

		}

		@When("User enter the mandatory fields Manufacturers page")
		public void user_enter_the_mandatory_fields_manufacturers_page() throws Exception {

			m.enter_the_mandatory_fields_manufacturers_page();
		}

		@When("Click on submit button Manufacturers page")
		public void click_on_submit_button_manufacturers_page() throws Exception {

			m.submit_button();

		}

		@Then("Manufacturers added successfully message is displayed")
		public void manufacturer_added_successfully_message_is_displayed() throws Exception {

			m.manufacturers_Added_Successfully_Message();
		}

		@Then("User Search the Manufacturers")
		public void user_search_the_manufacturers() throws Exception {

			m.Search_the_manufacturers();

		}

		@Then("User click on edit option Manufacturers page")
		public void user_click_on_edit_option_manufacturers_page() throws Exception {

			m.edit_option();
		}

		@Then("User edit the fields Manufacturers page")
		public void user_edit_the_fields_manufacturers_page() throws Exception {

			m.edit_the_fields();
		}

		@Then("User click on submit button Manufacturers page")
		public void user_click_on_submit_button_manufacturers_page() throws Exception {

			m.submit_btn();
		}

		@Then("Manufacturers updated successfully message is displayed")
		public void manufacturers_updated_successfully_message_is_displayed() throws Exception {

			m.Manufacturer_Updated_SuccessMsg();
		}

		@Then("User click on Filter button Manufacturers page")
		public void user_click_on_filter_button_manufacturers_page() throws Exception {

			m.filter_button_manufacturers_page();
		}

		@Then("User give the required details Manufacturers page")
		public void user_give_the_required_details_Manufacturers_page() throws Exception {

			m.give_the_required_details_manufacturers_page();
		}

		@Then("User click on Clear filter Manufacturers page")
		public void user_click_on_clear_filter_Manufacturers_page() throws Exception {

			m.click_on_clear_filter_manufacturers_page();
		}

	//Service vendors
		
		@Given("User navigate to Service Vendors page")
		public void user_navigate_to_service_vendors_page() throws Exception {

			sv = new ServiceVendors(driver);

			sv.navigate_to_serviceVendors_page();

		}

		@When("User click on add button Service Vendors page")
		public void user_click_on_add_button_service_vendors_page() throws Exception {

			sv.click_on_add_button();

		}

		@When("User enter the mandatory fields Service Vendors page")
		public void user_enter_the_mandatory_fields_service_vendors_page() throws Exception {

			sv.enter_the_mandatory_fields_serviceVendors_page();

		}

		@When("Click on submit button Service Vendors page")
		public void click_on_submit_button_service_vendors_page() throws Exception {
			sv.submit_button_serviceVendors_page();

		}

		@Then("Service Vendors added successfully message is displayed")
		public void service_vendors_added_successfully_message_is_displayed() throws Exception {

			sv.serviceVendors_added_successfully_message();
		}

		@Then("User Search the Service Vendors")
		public void user_search_the_service_vendors() throws Exception {
			sv.search_the_serviceVendors();

		}

		@Then("User click on edit option Service Vendors page")
		public void user_click_on_edit_option_service_vendors_page() throws Exception {

			sv.edit_option_serviceVendors_page();
		}

		@Then("User edit the fields Service Vendors page")
		public void user_edit_the_fields_service_vendors_page() throws Exception {
			sv.edit_the_fields_serviceVendors_page();

		}

		@Then("User click on submit button Service Vendors page")
		public void user_click_on_submit_button_service_vendors_page() throws Exception {

			sv.click_on_submit_button_serviceVendors_page();
		}

		@Then("Service Vendors updated successfully message is displayed")
		public void service_vendors_updated_successfully_message_is_displayed() throws Exception {

			sv.serviceVendors_updated_successfully_message();
		}

		@Then("User click on Filter button Service Vendors page")
		public void user_click_on_filter_button_service_vendors_page() throws Exception {

			sv.filter_button_serviceserviceVendors_page();
		}

		@Then("User give the required details Service Vendors page")
		public void user_give_the_required_details_service_vendors_page() throws Exception {

			sv.give_the_required_details();
		}

		@Then("User click on Clear filter Service Vendors page")
		public void user_click_on_clear_filter_service_vendors_page() throws Exception {

			sv.click_on_clear_filter_serviceserviceVendors_page();
		}
		
		
		
		
	
	//WNTY Vendors
		
		

		@Given("User navigate to WNTY Vendors page")
		public void user_navigate_to_wnty_vendors_page() throws Exception {

			w = new WNTYVendors(driver);

			w.navigate_to_WNTYVendors_page();
		}

		@When("User click on add button WNTY Vendors page")
		public void user_click_on_add_button_wnty_vendors_page() throws Exception {

			w.click_on_add_button();

		}

		@When("User enter the mandatory fields WNTY Vendors page")
		public void user_enter_the_mandatory_fields_wnty_vendors_page() throws Exception {

			w.enter_the_mandatory_fields_WNTYVendors_page();

		}

		@When("Click on submit button WNTY Vendors page")
		public void click_on_submit_button_wnty_vendors_page() throws Exception {

			w.submit_button_WNTYVendors_page();
		}

		@Then("WNTY Vendors added successfully message is displayed")
		public void wnty_vendors_added_successfully_message_is_displayed() throws Exception {

			w.WNTYVendors_added_successfully_message();

		}

		@Then("User Search the WNTY Vendors")
		public void user_search_the_wnty_vendors() throws Exception {

			w.search_the_WNTYVendors();

		}

		@Then("User click on edit option WNTY Vendors page")
		public void user_click_on_edit_option_wnty_vendors_page() throws Exception {

			w.edit_option_WNTYVendors_page();

		}

		@Then("User edit the fields WNTY Vendors page")
		public void user_edit_the_fields_wnty_vendors_page() throws Exception {

			w.edit_the_fields_WNTYVendors_page();

		}
	
		@Then("User click on submit button WNTY Vendors page")
		public void user_click_on_submit_button_wnty_vendors_page() throws Exception {

			w.click_on_submit_button_WNTYVendors_page();

		}

		@Then("WNTY Vendors updated successfully message is displayed")
		public void wnty_vendors_updated_successfully_message_is_displayed() throws Exception {

			w.WNTYVendors_updated_successfully_message();

		}

		@Then("User click on Filter button WNTY Vendors page")
		public void user_click_on_filter_button_wnty_vendors_page() throws Exception {

			w.filter_button_serviceWNTYVendors_page();

		}

		@Then("User give the required details WNTY Vendors page")
		public void user_give_the_required_details_wnty_vendors_page() throws Exception {

			w.give_the_required_details();

		}

		@Then("User click on Clear filter WNTY Vendors page")
		public void user_click_on_clear_filter_wnty_vendors_page() throws Exception {

			w.click_on_clear_filter_serviceWNTYVendors_page();

		}
		


}
