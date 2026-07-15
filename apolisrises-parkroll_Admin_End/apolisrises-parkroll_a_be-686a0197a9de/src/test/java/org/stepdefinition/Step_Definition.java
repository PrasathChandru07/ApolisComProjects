package org.stepdefinition;

import org.baseclass.FunctionalLibrary;
import org.pageobject.Parkroll_BE_Accounting;
import org.pageobject.Parkroll_BE_CustomBooking;
import org.pageobject.Parkroll_BE_Dashboard;
import org.pageobject.Parkroll_BE_GroupBooking;
import org.pageobject.Parkroll_BE_Login;
import org.pageobject.Parkroll_BE_ParkrollAccounting;
import org.pageobject.Parkroll_BE_Profile;
import org.pageobject.Parkroll_BE_PropertyDetails;
import org.pageobject.Parkroll_BE_RatesandInventory;
import org.pageobject.Parkroll_BE_Reports;
import org.pageobject.Parkroll_BE_ReservationSummary;
import org.pageobject.Parkroll_BE_Reservations;
import org.pageobject.Parkroll_BE_Sales;
import org.pageobject.Parkroll_BE_Stadium;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

/*
* 
* Step_Definition.java created on 08-08-2023
* 
* @author ID-0942
* 
*/

public class Step_Definition extends FunctionalLibrary {

	Parkroll_BE_Login login;
	Parkroll_BE_Dashboard Dashboard;
	Parkroll_BE_Reservations reservations;
	Parkroll_BE_ReservationSummary ReservationSummary;
	Parkroll_BE_PropertyDetails PropertyDetails;
	Parkroll_BE_RatesandInventory RatesandInventory;
	Parkroll_BE_GroupBooking GroupBooking;
	Parkroll_BE_Accounting accounting;
	Parkroll_BE_CustomBooking CustomBooking;
	Parkroll_BE_Stadium Stadium;
	Parkroll_BE_ParkrollAccounting ParkrollAccounting;
	Parkroll_BE_Reports reports;
	Parkroll_BE_Sales sales;
	Parkroll_BE_Profile Profile;
	
	/*
	 * 
	 * Login_Page created on 08-08-2023
	 * 
	 * @author ID-0942
	 * 
	 */

	@Given("User landing on the Login page")
	public void user_landing_on_the_login_page() throws Exception {

		login = new Parkroll_BE_Login(driver);

		login.browser_Launch();

	}

	@Given("User enter valid details")
	public void user_enter_valid_details() throws Exception {

		login.enter_Login_Credentials();

	}

	@When("User click submit button")
	public void user_click_submit_button() throws Exception {

		login.click_Submit_Button();

	}

	@When("User enter dashboard and get login successful toaster")
	public void user_enter_dashboard_and_get_login_successful_toaster() throws Exception {

		login.get_Sucessful_Toaster();

	}

	/*
	 * 
	 * Dashboard created on 10-08-2023
	 * 
	 * @author ID-0942
	 * 
	 */

	@Given("User landing on the Dashboard page")
	public void user_landing_on_the_dashboard_page() throws Exception {

		Dashboard = new Parkroll_BE_Dashboard(driver);

		Dashboard.landing_on_Dashboard();

	}

	@Given("User select all property")
	public void user_select_all_property() throws Exception {

		Dashboard.select_Property();
	}

	@When("User validate datas for using filter")
	public void user_validate_datas_for_using_filter() throws Exception {

		Dashboard.filter();

	}

	/*
	 * 
	 * Reservations created on 11-08-2023
	 * 
	 * @author ID-0942
	 * 
	 */

	@Given("User landing on the Reservations page")
	public void user_landing_on_the_reservations_page() throws Exception {

		reservations = new Parkroll_BE_Reservations(driver);

		reservations.reservation_Page();
	}

	@Given("User click reservation id")
	public void user_click_reservation_id() throws Exception {

		reservations.reservation_id();

	}

	@When("User click email notification button")
	public void user_click_email_notification_button() throws Exception {

		reservations.click_email_notification_button();

	}

	@When("User get success toaster")
	public void user_get_success_toaster() {

		reservations.get_success_toaster();

	}

	@When("User search reservation id")
	public void user_search_reservation_id() throws Exception {

		reservations.search_reservation_id();

	}

	@When("User click Refund Reservation? button")
	public void user_click_refund_reservation_button() throws Exception {

		reservations.click_refund_reservation_button();

	}

	@When("user enter refund amount")
	public void user_enter_refund_amount() throws Exception {

		reservations.enter_refund_amount();

	}

	@When("User click Refund Reservation? button for refund")
	public void user_click_refund_reservation_button_for_refund() throws Exception {

		reservations.click_refund_reservation_button_for_refund();

	}

	@When("User search other reservation id")
	public void user_search_other_reservation_id() throws Exception {

		reservations.search_other_reservation_id();

	}

	@When("User click Cancel Reservation? button")
	public void user_click_cancel_reservation_button() throws Exception {

		reservations.click_cancel_reservation_button();

	}

	@When("user enter cancellation amount for Cancel Reservation?")
	public void user_enter_cancellation_amount_for_cancel_reservation() throws Exception {

		reservations.enter_cancellation_amount();

	}

	@When("User click Cancel Reservation? button for refund")
	public void user_click_cancel_reservation_button_for_refund() throws Exception {

		reservations.cancel_reservation_button();

	}

	@When("User click filter button")
	public void user_click_filter_button() throws Exception {

		reservations.click_filter_button();

	}

	@When("User enter required details")
	public void user_enter_required_details() throws Exception {

		reservations.enter_required_details();

	}

	@When("user click clear button")
	public void user_click_clear_button() throws Exception {

		reservations.click_clear_button();

	}

	/*
	 * 
	 * Parkroll_BE_ReservationSummary.java created on 25-08-2023
	 * 
	 * @author ID-0942
	 * 
	 */

	@Given("User landing on the reservation summary page")
	public void user_landing_on_the_reservation_summary_page() throws Exception {

		ReservationSummary = new Parkroll_BE_ReservationSummary(driver);

		ReservationSummary.reservation_summary_page();

	}

	@Given("User select the property")
	public void user_select_the_property() throws Exception {

		ReservationSummary.select_the_property();
	}

	@When("User filter datas and view all datas")
	public void user_filter_datas_and_view_all_datas() throws Exception {

		ReservationSummary.filter_datas_and_view();

	}

	/*
	 * 
	 * Parkroll_BE_PropertyDetails.java created on 28-08-2023
	 * 
	 * @author ID-0942
	 * 
	 */
	@Given("User landing on the Property Details page and property list shown")
	public void user_landing_on_the_property_details_page_and_property_list_shown() throws Exception {

		PropertyDetails = new Parkroll_BE_PropertyDetails(driver);

		PropertyDetails.property_details_page();

	}

	@Given("User click a property and landed on location info page")
	public void user_click_a_property_and_landed_on_location_info_page() throws Exception {

		PropertyDetails.click_a_property();

	}

	@When("User click location details button and validate the details")
	public void user_click_location_details_button_and_validate_the_details() throws Exception {

		PropertyDetails.location_details();

	}

	@When("User click additional admins button and validate the details")
	public void user_click_additional_admins_button_and_validate_the_details() throws Exception {

		PropertyDetails.additional_admins();

	}

	/*
	 * 
	 * Parkroll_BE_PropertyDetails.java created on 28-08-2023
	 * 
	 * @author ID-0942
	 * 
	 */
	@Given("User landing on the Rates and Inventory page")
	public void user_landing_on_the_rates_and_inventory_page() throws Exception {

		RatesandInventory = new Parkroll_BE_RatesandInventory(driver);

		RatesandInventory.rates_and_inventory_page();

	}

	@Given("User select Madison St. Building property")
	public void user_select_madison_st_building_property() {

		RatesandInventory.select_madison_st_building_property();

	}

	@When("User validate Base Inventory and Rates")
	public void user_validate_base_inventory_and_rates() throws Exception {

		RatesandInventory.validate_base_inventory_and_rates();

	}

	@When("User validate Change Daily Inventory and Rates to Default")
	public void user_validate_change_daily_inventory_and_rates_to_default() throws Exception {

		RatesandInventory.change_daily_inventory();

	}

	@When("User validate Daily Inventory Exceptions")
	public void user_validate_daily_inventory_exceptions() throws Exception {

		RatesandInventory.daily_inventory_exceptions();

	}

	@When("User validate Rates and Blackouts")
	public void user_validate_rates_and_blackouts() throws Exception {

		RatesandInventory.rates_and_blackouts();

	}

	@When("User validate Filter by Date")
	public void user_validate_filter_by_date() {

		RatesandInventory.filter_by_date();

	}

	@When("User validate Exception")
	public void user_validate_exception() throws Exception {

		RatesandInventory.validate_exception();

	}

	@When("User validate Daily Rates")
	public void user_validate_daily_rates() throws Exception {

		RatesandInventory.daily_rates();

	}

	@When("User click Update Rates and Sold Out Dates")
	public void user_click_update_rates_and_sold_out_dates() throws Exception {

		RatesandInventory.update_rates_and_sold_out_date();

	}

	/*
	 * 
	 * Parkroll_BE_GroupBooking.java created on 31-08-2023
	 * 
	 * @author ID-0942
	 * 
	 */

	@Given("User landing on the Group Booking page")
	public void user_landing_on_the_group_booking_page() throws Exception {

		GroupBooking = new Parkroll_BE_GroupBooking(driver);

		GroupBooking.group_booking_page();

	}

	@Given("User click rates and inventory button")
	public void user_click_rates_and_inventory_button() throws Exception {

		GroupBooking.rates_and_inventory();

	}

	@When("User select Madison St. Building property in group booking")
	public void user_select_madison_st_building_property_in_group_booking() {

		GroupBooking.madison_st_building_property();

	}

	@When("User Edit Default Rate & Parking Spots")
	public void user_edit_default_rate_parking_spots() throws Exception {

		GroupBooking.edit_default_rate_parking_spots();

	}

	@When("User Change All Rates to Default")
	public void user_change_all_rates_to_default() throws Exception {

		GroupBooking.change_all_rates_to_default();

	}

	@When("User Change Daily Rates")
	public void user_change_daily_rates() throws Exception {

		GroupBooking.change_daily_rates();

	}

	@When("User click Update Rates and Sold Out Dates in group booking")
	public void user_click_update_rates_and_sold_out_dates_in_group_booking() throws Exception {

		GroupBooking.update_rates_and_sold_out_dates();
	}

	@When("User again click rates and inventory button")
	public void user_again_click_rates_and_inventory_button() throws Exception {

		GroupBooking.click_rates_and_inventory_button();

	}

	@When("User click again reservation button")
	public void user_click_again_reservation_button() throws Exception {

		GroupBooking.reservation_button();

	}

	@When("User landing on group booking revation list")
	public void user_landing_on_group_booking_revation_list() throws Exception {

		GroupBooking.group_booking_revation_list();

	}

	/*
	 * 
	 * Parkroll_BE_Accounting.java created on 07-09-2023
	 * 
	 * @author ID-0942
	 * 
	 */

	@Given("User landing on the Accounting page")
	public void user_landing_on_the_accounting_page() throws Exception {

		accounting = new Parkroll_BE_Accounting(driver);

		accounting.accounting_page();

	}

	@Given("User select property and filter by date")
	public void user_select_property_and_filter_by_date() {

		accounting.select_property_and_filter_by_date();

	}

	@When("User validate property list")
	public void user_validate_property_list() throws Exception {

		accounting.validate_property_list();

	}

	@When("User validate reservation booked list")
	public void user_validate_reservation_booked_list() throws Exception {

		accounting.validate_reservation_booked_list();

	}

	@When("User validate reservation cancelled list")
	public void user_validate_reservation_cancelled_list() throws Exception {

		accounting.validate_reservation_cancelled_list();

	}

	/*
	 * 
	 * Parkroll_BE_CustomBooking.java created on 08-09-2023
	 * 
	 * @author ID-0942
	 * 
	 */

	@Given("User landing on the Custom Booking page")
	public void user_landing_on_the_custom_booking_page() throws Exception {

		CustomBooking = new Parkroll_BE_CustomBooking(driver);

		CustomBooking.custom_booking_page();

	}

	@Given("User validate filter and select property")
	public void user_validate_filter_and_select_property() throws Exception {

		CustomBooking.filter_and_select_property();

	}

	@Given("User search valid reservation id")
	public void user_search_valid_reservation_id() {

		CustomBooking.valid_reservation_id();

	}

	@Given("User click reservation id and validate online booking")
	public void user_click_reservation_id_and_validate_online_booking() throws Exception {

		CustomBooking.click_reservation_id_and_validate_online_booking();

	}

	@Given("User click offline booking button")
	public void user_click_offline_booking_button() throws Exception {

		CustomBooking.offline_booking_button();
	}

	@Given("User validate filter and select property of offline booking")
	public void user_validate_filter_and_select_property_of_offline_booking() {

		CustomBooking.validate_filter_and_select_property_of_offline_booking();

	}

	@Given("User search valid reservation id of offline booking")
	public void user_search_valid_reservation_id_of_offline_booking() throws Exception {

		CustomBooking.search_valid_reservation_id_of_offline_booking();

	}

	@Given("User click reservation id and validate offline booking")
	public void user_click_reservation_id_and_validate_offline_booking() throws Exception {

		CustomBooking.click_reservation_id_and_validate_offline_booking();

	}

	/*
	 * 
	 * Parkroll_BE_Stadium.java created on 12-09-2023
	 * 
	 * @author ID-0942
	 * 
	 */

	@Given("User landing on the Stadium group page")
	public void user_landing_on_the_stadium_group_page() throws Exception {

		Stadium = new Parkroll_BE_Stadium(driver);

		Stadium.stadium_group_page();

	}

	@Given("User click add button")
	public void user_click_add_button() throws Exception {

//		Stadium.click_add();

	}

	@Given("User enter all details and click submit button")
	public void user_enter_all_details_and_click_submit_button() throws Exception {

//		Stadium.enter_all_details_and_click_submit();

	}

	@Given("User search stadium and edit")
	public void user_search_stadium_and_edit() throws Exception {

//		Stadium.search_stadium_and_edit();

	}

	@Given("User click stadium event button")
	public void user_click_stadium_event_button() throws Exception {

		Stadium.click_stadium_event();

	}

	@Given("User adds an event to the stadium")
	public void user_adds_an_event_to_the_stadium() throws Exception {

//		Stadium.adds_an_event();

	}

	@Given("User get sadium details saved successfully popup")
	public void user_get_sadium_details_saved_successfully_popup() throws Exception {

//		Stadium.get_sadium_details_saved_successfully_popup();

	}

	@Given("User search stadium event and edit")
	public void user_search_stadium_event_and_edit() throws Exception {

		Stadium.search_stadium_event_and_edit();
	}

	@Given("User add additional event and click submit button")
	public void user_add_additional_event_and_click_submit_button() throws Exception {

		Stadium.add_additional_event();

	}

	@Given("User get sadium details saved successfully popup of additional event")
	public void user_get_sadium_details_saved_successfully_popup_of_additional_event() throws Exception {

		Stadium.get_sadium_details_saved_successfully_popup_of_additional_event();
	}

	/*
	 * 
	 * Parkroll_BE_ParkrollAccounting.java created on 26-09-2023
	 * 
	 * @author ID-0942
	 * 
	 */

	@Given("User landing on the Parkroll Accounting page")
	public void user_landing_on_the_parkroll_accounting_page() throws Exception {

		ParkrollAccounting = new Parkroll_BE_ParkrollAccounting(driver);

		ParkrollAccounting.landing_on_the_parkroll_accounting();

	}

	@Given("User filter property list by from and to date")
	public void user_filter_property_list_by_from_and_to_date() throws Exception {

		ParkrollAccounting.filter_property_list_by_from_and_to_date();

	}

	@When("User click on reservation booked button on particular property and view the list")
	public void user_click_on_reservation_booked_button_on_particular_property_and_view_the_list() throws Exception {

		ParkrollAccounting.reservation_booked_button();

	}

	@When("User click on reservation cancelled button on particular property and view the list")
	public void user_click_on_reservation_cancelled_button_on_particular_property_and_view_the_list() throws Exception {

		ParkrollAccounting.reservation_cancelled_button();

	}

	/*
	 * 
	 * Parkroll_BE_Reports.java created on 27-09-2023
	 * 
	 * @author ID-0942
	 * 
	 */

	@Given("User landing on the Reports page")
	public void user_landing_on_the_reports_page() throws Exception {

		reports = new Parkroll_BE_Reports(driver);

		reports.landing_on_the_reports_page();

	}

	@Given("User select all properties")
	public void user_select_all_properties() throws Exception {

		reports.select_all_properties();

	}

	@When("User validate the reports by monthly quarterly filters")
	public void user_validate_the_reports_by_monthly_quarterly_filters() {

		reports.validate_the_reports();

	}

	/*
	 * 
	 * Parkroll_BE_Sales.java created on 04-10-2023
	 * 
	 * @author ID-0942
	 * 
	 */

	@Given("User landing on the property page")
	public void user_landing_on_the_property_page() throws Exception {

		sales = new Parkroll_BE_Sales(driver);

		sales.landing_on_the_property_page();

	}

	@Given("User click add button for property add")
	public void user_click_add_button_for_property_add() throws Exception {

//		sales.click_add_button();

	}

	@Given("User enter basic information")
	public void user_enter_basic_information() throws Exception {

//		sales.enter_basic_information();

	}

	@Given("User click required parking options")
	public void user_click_required_parking_options() throws Exception {

//		sales.click_required_parking_options();

	}

	@Given("User click required Services")
	public void user_click_required_services() throws Exception {

//		sales.click_required_services();

	}

	@Given("User click required Amenities")
	public void user_click_required_amenities() throws Exception {

//		sales.click_re/quired_amenities();
		
	}

	@Given("User click required Ride Options")
	public void user_click_required_ride_options() throws Exception {

//		sales.required_ride_options();
		
	}

	@Given("User enter locations")
	public void user_enter_locations() throws Exception {

//		sales.enter_locations();
		
	}

	@Given("User enter other details")
	public void user_enter_other_details() throws Exception {

//		sales.enter_other_details();
		
	}

	@Given("User enter policies")
	public void user_enter_policies() throws Exception {

//		sales.enter_policies();
		
	}

	@Given("User enter Taxes")
	public void user_enter_taxes() throws Exception {

//		sales.enter_taxes();
		
	}

	@Given("User click on save button")
	public void user_click_on_save_button() throws Exception {

//		sales.click_on_save_button();
		
	}

	@Given("User search the particular property")
	public void user_search_the_particular_property() throws Exception {

		sales.search_the_property();
		
	}

	@Given("User adds notes to the property")
	public void user_adds_notes_to_the_property() throws Exception {

//		sales.adds_notes();
		
	}

	@Given("User view the notes")
	public void user_view_the_notes() throws Exception {

//		sales.view_the_notes();
		
	}

	@Given("User view the property")
	public void user_view_the_property() throws Exception {

//		sales.view_the_property();
		
	}

	@Given("User click on filter button")
	public void user_click_on_filter_button() throws Exception {

		sales.click_on_filter_button();
		
	}

	@Given("User filter by state city and status")
	public void user_filter_by_state_city_and_status() {

		sales.filter_by_state_city_and_status();
		
	}
	
	/*
	 * 
	 * Parkroll_BE_Profile.java created on 13-10-2023
	 * 
	 * @author ID-0942
	 * 
	 */
	
	@Given("User landing on the profile page")
	public void user_landing_on_the_profile_page() throws Exception {
	    
		Profile = new Parkroll_BE_Profile(driver);
		
		Profile.ProfilePage();
	}

	@Given("User click on forgot password button")
	public void user_click_on_forgot_password_button() throws Exception {
	    
		Profile.ClickChangePasswordBtn();
		
	}

	@Given("User fill required fields")
	public void user_fill_required_fields() {
	    
	    
	}

	@Given("User click on the submit button and verifiy the popup")
	public void user_click_on_the_submit_button_and_verifiy_the_popup() {
	    
	    
	}

}
