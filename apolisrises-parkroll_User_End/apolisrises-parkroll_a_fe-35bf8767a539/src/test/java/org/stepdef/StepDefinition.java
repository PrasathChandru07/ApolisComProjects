package org.stepdef;

/*
* 
* StepDefinition.java created on 24-05-2022
* 
* @author ID-0942
* 
*/
import org.baseclass.FunctionalLibrary;
import org.contentValidationPageObject.ContactUs;
import org.contentValidationPageObject.ExtendParking;
import org.contentValidationPageObject.HowitworksPageObject;
import org.contentValidationPageObject.MyOrders;
import org.contentValidationPageObject.ParkingRentals;
import org.contentValidationPageObject.StaticPage;
import org.groupParkingPageObject.LaxProperty_GroupBooking;
import org.groupParkingPageObject.LosangelesPropperty_GroupBooking;
import org.groupParkingPageObject.ManhattanProperty_GroupBooking;
import org.groupParkingPageObject.McikansasProperty_GroupBooking;
import org.groupParkingPageObject.PasadenaProperty_GroupBooking;
import org.groupParkingPageObject.VisaliaProperty_GroupBooking;
import org.groupParkingPageObject.WeehawkenProperty_GroupBooking;
import org.hourlyParkingPageObject.EnfieldProperty_HourlyBooking;
import org.hourlyParkingPageObject.HollywoodProperty_HourlyBooking;
import org.hourlyParkingPageObject.Login;
import org.hourlyParkingPageObject.LosangelesProperty_HourlyBooking;
import org.hourlyParkingPageObject.ManhattanPropery_HourlyBooking;
import org.hourlyParkingPageObject.Mci_kansasProperty_HourlyBooking;
import org.hourlyParkingPageObject.NewarkProperty_HourlyBooking;
import org.hourlyParkingPageObject.NewyorkProperty_HourlyBooking;
import org.hourlyParkingPageObject.PasadenaProperty_HourlyBooking;
import org.hourlyParkingPageObject.Register;
import org.hourlyParkingPageObject.VisaliaProperty_HourlyBooking;
import org.hourlyParkingPageObject.WeehawkenProperty_HourlyBooking;
import org.hourlyParkingPageObject.WestSpringfieldProperty_HourlyBooking;
import org.monthlyParkingPageObject.LaxProperty_MonthlyBooking;
import org.monthlyParkingPageObject.LosAngelesProperty_MonthlyBooking;
import org.monthlyParkingPageObject.ManhattanProperty_MonthlyBooking;
import org.monthlyParkingPageObject.NewyorkProperty_MonthlyBooking;
import org.monthlyParkingPageObject.PasadenaProperty_MonthlyBooking;
import org.monthlyParkingPageObject.VisaliaProperty_MonthlyBooking;
import org.monthlyParkingPageObject.WeehawkenProperty_MonthlyBooking;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends FunctionalLibrary {

	Register r;
	Login l;
	ManhattanPropery_HourlyBooking m;
	LosangelesProperty_HourlyBooking lax;
	PasadenaProperty_HourlyBooking pas;
	HollywoodProperty_HourlyBooking hollywood;
	WeehawkenProperty_HourlyBooking w;
	NewyorkProperty_HourlyBooking n;
	Mci_kansasProperty_HourlyBooking mci;
	NewarkProperty_HourlyBooking nj;
	EnfieldProperty_HourlyBooking Enfield;
	WestSpringfieldProperty_HourlyBooking westsf;
	VisaliaProperty_HourlyBooking V;
	ManhattanProperty_MonthlyBooking ManhattanMonthly;
	LosAngelesProperty_MonthlyBooking LosAngelesMonthly;
	LaxProperty_MonthlyBooking LaxMonthly;
	PasadenaProperty_MonthlyBooking PasadenaMonthly;
	WeehawkenProperty_MonthlyBooking WeehawkenMonthly;
	NewyorkProperty_MonthlyBooking NewyorkMonthly;
	VisaliaProperty_MonthlyBooking VisaliaMonthly;
	ManhattanProperty_GroupBooking ManhattanGroup;
	LosangelesPropperty_GroupBooking LosangelesGroup;
	LaxProperty_GroupBooking LaxGroup;
	PasadenaProperty_GroupBooking PasadenaGroup;
	WeehawkenProperty_GroupBooking WeehawkenGroup;
	McikansasProperty_GroupBooking McikansasGroup;
	VisaliaProperty_GroupBooking VisaliaGroup;
	ExtendParking ExtendParking;
	HowitworksPageObject howitworks;
	ParkingRentals parkingrentals;
	MyOrders orders;
	ContactUs ContactUs;
	StaticPage StaticPage;
	

	@Given("User landing on the homepage")
	public void user_landing_on_the_homepage() throws Exception {

		r = new Register(driver);

		r.browser();

	}

	@Given("User click on the login button")
	public void user_click_on_the_login_button() throws Exception {

		r.loginBtn();

	}

	@When("User click on register instantly button")
	public void user_click_on_register_instantly_button() throws Exception {

		r.registerInstantly();

	}

	@When("User enter valid details")
	public void user_enter_valid_details() throws Exception {

		r.registrationDetails();
	}

	@When("User click create account button")
	public void user_click_create_account_button() throws Exception {

		r.createAccount();
	}

	@When("User landing on the My order page")
	public void user_landing_on_the_my_order_page() {

	}

	@Given("User landing on the home Page")
	public void user_landing_on_the_home_page() throws Exception {

		l = new Login(driver);

		l.browser();

	}

	@Given("User click on the login button for login")
	public void user_click_on_the_login_button_for_login() throws Exception {

		l.login();
	}

	@When("User enter valid details for login")
	public void user_enter_valid_details_for_login() throws Exception {

		l.enterValidCredentials();
	}

	@When("User click on the Stay signed in check box")
	public void user_click_on_the_stay_signed_in_check_box() throws Exception {

		l.clickontheStaysignedincheckbox();
	}

	@When("User click signin button and user logged in successfully")
	public void user_click_signin_button_and_user_logged_in_successfully() throws Exception {

		l.signInBtn();
	}

	// Manhattan property3

	@Given("User landing on the Parkroll homepage")
	public void user_landing_on_the_parkroll_homepage() throws Exception {

		m = new ManhattanPropery_HourlyBooking(driver);

		m.parkrollhomepagebtn();
	}

	@Given("User enter location\\(manhattan)")
	public void user_enter_location_manhattan() throws Exception {

		m.enterLocation();

	}

	@When("User enter arrive after and exit before date")
	public void user_enter_arrive_after_and_exit_before_date() throws Exception {

		m.changeArrivalafterandExitbeforeDate();
	}

	@When("User click on courtyard edgewater nyc area book now button")
	public void user_click_on_courtyard_edgewater_nyc_area_book_now_button() throws Exception {

		m.courtyardEdgeWaterBooknowBtn();
	}

	@When("User validate property details and click book now button")
	public void user_validate_property_details_and_click_book_now_button() throws Exception {

		m.propertyDetailsandBookNowBtn();
	}

	@Then("User validate parking times and select parking type, then click proceed to checkout button")
	public void user_validate_parking_times_and_select_parking_type_then_click_proceed_to_checkout_button()
			throws Exception {

		m.proceedButton();

	}

	@Then("User enter checkout details and card details")
	public void user_enter_checkout_details_and_card_details() throws Exception {

		m.billingDetail();
	}

	@Then("User click pay button")
	public void user_click_pay_button() throws Exception {

		m.payButton();

	}

	@Then("User get Reservation confirmation id")
	public void user_get_reservation_confirmation_id() throws Exception {

		m.confirmationID();
	}

	@Given("User landing on the Parkroll homepage and enter location\\(Losangeles)")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_losangeles() throws Exception {

		lax = new LosangelesProperty_HourlyBooking(driver);

		lax.parkrollhomepagebtnlax();
		lax.enterLocationlax();
	}

	@When("User enter arrive after and exit before date on Losangeles")
	public void user_enter_arrive_after_and_exit_before_date_on_losangeles() throws Exception {

		lax.changeArrivalafterandExitbeforeDatelax();
	}

	@When("User click on Sonesta LAX book now button")
	public void user_click_on_sonesta_lax_book_now_button() throws Exception {
		lax.laxBooknowBtn();

	}

	@When("User validate property details and click book now button on Losangeles")
	public void user_validate_property_details_and_click_book_now_button_on_losangeles() throws Exception {
		lax.propertyDetailsandBookNowBtnlax();

	}

	@Then("User validate parking time and select parking type, then click proceed to checkout button")
	public void user_validate_parking_time_and_select_parking_type_then_click_proceed_to_checkout_button()
			throws Exception {
		lax.proceedButtonlax();

	}

	@Then("User enter checkout details and card details on Losangeles")
	public void user_enter_checkout_details_and_card_details_on_losangeles() throws Exception {
		lax.billingDetaillax();

	}

	@Then("User click pay button on Losangeles")
	public void user_click_pay_button_on_losangeles() throws Exception {

		lax.payButtonlax();
	}

	@Then("User get Reservation confirmation id on Losangeles")
	public void user_get_reservation_confirmation_id_on_losangeles() throws Exception {

		lax.confirmationIDlax();
	}

	@Given("User landing on the Parkroll homepage and enter location\\(Pasadena)")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_pasadena() throws Exception {

		pas = new PasadenaProperty_HourlyBooking(driver);

		pas.parkrollhomepagebtnPasadena();
		pas.enterLocationPasadena();
	}

	@When("User enter arrive after and exit before date on Pasadena")
	public void user_enter_arrive_after_and_exit_before_date_on_pasadena() throws Exception {
		pas.changeArrivalafterandExitbeforeDatePasadena();

	}

	@When("User click on Pasadena book now button")
	public void user_click_on_pasadena_book_now_button() throws Exception {
		pas.ColoradoBlvdPasadenaBooknowBtn();

	}

	@When("User validate property details and click book now button on Pasadena")
	public void user_validate_property_details_and_click_book_now_button_on_pasadena() throws Exception {
		pas.propertyDetailsandBookNowBtnPasadena();

	}

	@Then("User validate parking time and select parking type, then click proceed to checkout button\\(Pasadena)")
	public void user_validate_parking_time_and_select_parking_type_then_click_proceed_to_checkout_button_pasadena()
			throws Exception {

		pas.proceedButtonPasadena();
	}

	@Then("User enter checkout details and card details on Pasadena")
	public void user_enter_checkout_details_and_card_details_on_pasadena() throws Exception {
		pas.billingDetailPasadena();

	}

	@Then("User click pay button on Pasadena")
	public void user_click_pay_button_on_pasadena() throws Exception {
		pas.payButtonPasadena();

	}

	@Then("User get Reservation confirmation id on Pasadena")
	public void user_get_reservation_confirmation_id_on_pasadena() throws Exception {
		pas.confirmationIDPasadena();

	}

	@Given("User landing on the Parkroll homepage and enter location\\(Hollywood)")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_hollywood() throws Exception {
		hollywood = new HollywoodProperty_HourlyBooking(driver);

		hollywood.parkrollhomepagebtnHollywood();

		hollywood.enterLocationHollywood();
	}

	@When("User enter arrive after and exit before date on Hollywood")
	public void user_enter_arrive_after_and_exit_before_date_on_hollywood() throws Exception {
		hollywood.changeArrivalafterandExitbeforeDateHollywood();

	}

	@When("User click on Hollywood book now button")
	public void user_click_on_hollywood_book_now_button() throws Exception {

		hollywood.SheratonUniversalHotelBooknowBtn();
	}

	@When("User validate property details and click book now button on Hollywood")
	public void user_validate_property_details_and_click_book_now_button_on_hollywood() throws Exception {

		hollywood.propertyDetailsandBookNowBtnHollywood();

	}

	@Then("User validate parking time and select parking type, then click proceed to checkout button\\(Hollywood)")
	public void user_validate_parking_time_and_select_parking_type_then_click_proceed_to_checkout_button_hollywood()
			throws Exception {

		hollywood.proceedButtonHollywood();

	}

	@Then("User enter checkout details and card details on Hollywood")
	public void user_enter_checkout_details_and_card_details_on_hollywood() throws Exception {

		hollywood.billingDetailHollywood();
	}

	@Then("User click pay button on Hollywood")
	public void user_click_pay_button_on_hollywood() throws Exception {

		hollywood.payButtonHollywood();
	}

	@Then("User get Reservation confirmation id on Hollywood")
	public void user_get_reservation_confirmation_id_on_hollywood() throws Exception {

		hollywood.confirmationIDHollywood();
	}

	@Given("User landing on the Parkroll homepage and enter location\\(Weehawken)")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_weehawken() throws Exception {

		w = new WeehawkenProperty_HourlyBooking(driver);
		w.parkrollhomepagebtnWeehawken();
		w.enterLocationWeehawken();
	}

	@When("User enter arrive after and exit before date on Weehawken")
	public void user_enter_arrive_after_and_exit_before_date_on_weehawken() throws Exception {

		w.changeArrivalafterandExitbeforeDateWeehawken();

	}

	@When("User click on Weehawken book now button")
	public void user_click_on_weehawken_book_now_button() throws Exception {
		w.Gateway1700ParkAveParkAvenueWeehawkenNJBooknowBtn();

	}

	@When("User validate property details and click book now button on Weehawken")
	public void user_validate_property_details_and_click_book_now_button_on_weehawken() throws Exception {

		w.propertyDetailsandBookNowBtnWeehawken();
	}

	@Then("User validate parking time and select parking type, then click proceed to checkout button\\(Weehawken)")
	public void user_validate_parking_time_and_select_parking_type_then_click_proceed_to_checkout_button_weehawken()
			throws Exception {

		w.proceedButtonWeehawken();
	}

	@Then("User enter checkout details and card details on Weehawken")
	public void user_enter_checkout_details_and_card_details_on_weehawken() throws Exception {
		w.billingDetailWeehawken();

	}

	@Then("User click pay button on Weehawken")
	public void user_click_pay_button_on_weehawken() throws Exception {
		w.payButtonWeehawken();

	}

	@Then("User get Reservation confirmation id on Weehawken")
	public void user_get_reservation_confirmation_id_on_weehawken() throws Exception {
		w.confirmationIDWeehawken();

	}

	@Given("User landing on the Parkroll homepage and enter location\\(Newyork)")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_newyork() throws Exception {

		n = new NewyorkProperty_HourlyBooking(driver);
		n.parkrollhomepagebtnNewyork();
		n.enterLocationNewyork();
	}

	@When("User enter arrive after and exit before date on Newyork")
	public void user_enter_arrive_after_and_exit_before_date_on_newyork() throws Exception {
		n.changeArrivalafterandExitbeforeDateNewyork();

	}

	@When("User click on Newyork book now button")
	public void user_click_on_newyork_book_now_button() throws Exception {
		n.ManhattanPremiumParkingBooknowBtn();

	}

	@When("User validate property details and click book now button on Newyork")
	public void user_validate_property_details_and_click_book_now_button_on_newyork() throws Exception {
		n.propertyDetailsandBookNowBtnNewyork();

	}

	@Then("User validate parking time and select parking type, then click proceed to checkout button\\(Newyork)")
	public void user_validate_parking_time_and_select_parking_type_then_click_proceed_to_checkout_button_newyork()
			throws Exception {
		n.proceedButtonNewyork();

	}

	@Then("User enter checkout details and card details on Newyork")
	public void user_enter_checkout_details_and_card_details_on_newyork() throws Exception {
		n.billingDetailNewyork();

	}

	@Then("User click pay button on Newyork")
	public void user_click_pay_button_on_newyork() throws Exception {
		n.payButtonNewyork();

	}

	@Then("User get Reservation confirmation id on Newyork")
	public void user_get_reservation_confirmation_id_on_newyork() throws Exception {
		n.confirmationIDNewyork();

	}

	@Given("User landing on the Parkroll homepage and enter location\\(mci_kansas)")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_mci_kansas() throws Exception {

		mci = new Mci_kansasProperty_HourlyBooking(driver);

		mci.parkrollhomepagebtnMci_kansas();

		mci.enterLocationMci_kansas();
	}

	@When("User enter arrive after and exit before date on mci_kansas")
	public void user_enter_arrive_after_and_exit_before_date_on_mci_kansas() throws Exception {

		mci.changeArrivalafterandExitbeforeDateMci_kansas();

	}

	@When("User click on mci_kansas book now button")
	public void user_click_on_mci_kansas_book_now_button() throws Exception {

		mci.HiltonKansasCityAirportBooknowBtn();

	}

	@When("User validate property details and click book now button on mci_kansas")
	public void user_validate_property_details_and_click_book_now_button_on_mci_kansas() throws Exception {

		mci.propertyDetailsandBookNowBtnMci_kansas();

	}

	@Then("User validate parking time and select parking type, then click proceed to checkout button\\(mci_kansas)")
	public void user_validate_parking_time_and_select_parking_type_then_click_proceed_to_checkout_button_mci_kansas()
			throws Exception {

		mci.proceedButtonMci_kansas();

	}

	@Then("User enter checkout details and card details on mci_kansas")
	public void user_enter_checkout_details_and_card_details_on_mci_kansas() throws Exception {

		mci.billingDetailMci_kansas();

	}

	@Then("User click pay button on mci_kansas")
	public void user_click_pay_button_on_mci_kansas() throws Exception {

		mci.payButtonMci_kansas();

	}

	@Then("User get Reservation confirmation id on mci_kansas")
	public void user_get_reservation_confirmation_id_on_mci_kansas() throws Exception {

		mci.confirmationIDMci_kansas();

	}

	@Given("User landing on the Parkroll homepage and enter location\\(Newark)")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_newark() throws Exception {

		nj = new NewarkProperty_HourlyBooking(driver);
		nj.parkrollhomepagebtnNewark();
		nj.enterLocationNewark();

	}

	@When("User enter arrive after and exit before date on Newark")
	public void user_enter_arrive_after_and_exit_before_date_on_newark() throws Exception {

		nj.changeArrivalafterandExitbeforeDateNewark();

	}

	@When("User click on Newark book now button")
	public void user_click_on_newark_book_now_button() throws Exception {

		nj.DoubletreeByHiltonNewarkAirportBooknowBtn();

	}

	@When("User validate property details and click book now button on Newark")
	public void user_validate_property_details_and_click_book_now_button_on_newark() throws Exception {

		nj.propertyDetailsandBookNowBtnNewark();

	}

	@Then("User validate parking time and select parking type, then click proceed to checkout button\\(Newark)")
	public void user_validate_parking_time_and_select_parking_type_then_click_proceed_to_checkout_button_newark()
			throws Exception {

		nj.proceedButtonNewyork();

	}

	@Then("User enter checkout details and card details on Newark")
	public void user_enter_checkout_details_and_card_details_on_newark() throws Exception {

		nj.billingDetailNewyork();

	}

	@Then("User click pay button on Newark")
	public void user_click_pay_button_on_newark() throws Exception {

		nj.payButtonNewark();

	}

	@Then("User get Reservation confirmation id on Newark")
	public void user_get_reservation_confirmation_id_on_newark() throws Exception {

		nj.confirmationIDNewark();

	}

	@Given("User landing on the Parkroll homepage and enter location\\(Enfield)")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_enfield() throws Exception {

		Enfield = new EnfieldProperty_HourlyBooking(driver);
		Enfield.parkrollhomepagebtnEnfield();
		Enfield.enterLocationEnfield();
	}

	@When("User enter arrive after and exit before date on Enfield")
	public void user_enter_arrive_after_and_exit_before_date_on_enfield() throws Exception {

		Enfield.changeArrivalafterandExitbeforeDateEnfield();

	}

	@When("User click on Enfield book now button")
	public void user_click_on_enfield_book_now_button() throws Exception {

		Enfield.FairfieldInnandSuitesSpringfieldEnfieldBooknowBtn();

	}

	@When("User validate property details and click book now button on Enfield")
	public void user_validate_property_details_and_click_book_now_button_on_enfield() throws Exception {

		Enfield.propertyDetailsandBookNowBtnEnfield();

	}

	@Then("User validate parking time and select parking type, then click proceed to checkout button\\(Enfield)")
	public void user_validate_parking_time_and_select_parking_type_then_click_proceed_to_checkout_button_enfield()
			throws Exception {

		Enfield.proceedButtonEnfield();

	}

	@Then("User enter checkout details and card details on Enfield")
	public void user_enter_checkout_details_and_card_details_on_enfield() throws Exception {

		Enfield.billingDetailEnfield();

	}

	@Then("User click pay button on Enfield")
	public void user_click_pay_button_on_enfield() throws Exception {

		Enfield.payButtonEnfield();

	}

	@Then("User get Reservation confirmation id on Enfield")
	public void user_get_reservation_confirmation_id_on_enfield() throws Exception {

		Enfield.confirmationIDEnfield();

	}

	@Given("User landing on the Parkroll homepage and enter location\\(WestSpringfield)")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_west_springfield() throws Exception {

		westsf = new WestSpringfieldProperty_HourlyBooking(driver);

		westsf.parkrollhomepagebtnWestSpringfield();
		westsf.enterLocationWestSpringfield();
	}

	@When("User enter arrive after and exit before date on WestSpringfield")
	public void user_enter_arrive_after_and_exit_before_date_on_west_springfield() throws Exception {

		westsf.changeArrivalafterandExitbeforeDateWestSpringfield();

	}

	@When("User click on WestSpringfield book now button")
	public void user_click_on_west_springfield_book_now_button() throws Exception {

		westsf.HamptonInnWestSpringfieldBooknowBtn();

	}

	@When("User validate property details and click book now button on EnfWestSpringfieldield")
	public void user_validate_property_details_and_click_book_now_button_on_enf_west_springfieldield()
			throws Exception {

		westsf.propertyDetailsandBookNowBtnWestSpringfield();

	}

	@Then("User validate parking time and select parking type, then click proceed to checkout button\\(WestSpringfield)")
	public void user_validate_parking_time_and_select_parking_type_then_click_proceed_to_checkout_button_west_springfield()
			throws Exception {

		westsf.proceedButtonWestSpringfield();

	}

	@Then("User enter checkout details and card details on WestSpringfield")
	public void user_enter_checkout_details_and_card_details_on_west_springfield() throws Exception {

		westsf.billingDetailWestSpringfield();

	}

	@Then("User click pay button on WestSpringfield")
	public void user_click_pay_button_on_west_springfield() throws Exception {

		westsf.payButtonWestSpringfield();

	}

	@Then("User get Reservation confirmation id on WestSpringfield")
	public void user_get_reservation_confirmation_id_on_west_springfield() throws Exception {

		westsf.confirmationIDWestSpringfield();

	}

	@Given("User landing on the Parkroll homepage and enter location\\(Visalia)")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_visalia() throws Exception {

		V = new VisaliaProperty_HourlyBooking(driver);
		V.parkrollhomepagebtnVisalia();
		V.enterLocationVisalia();

	}

	@When("User enter arrive after and exit before date on Visalia")
	public void user_enter_arrive_after_and_exit_before_date_on_visalia() throws Exception {

		V.changeArrivalafterandExitbeforeDateVisalia();

	}

	@When("User click on Visalia book now button")
	public void user_click_on_visalia_book_now_button() throws Exception {

		V.MarriottVisaliaattheConventionCenterBooknowBtn();

	}

	@When("User validate property details and click book now button on Visalia")
	public void user_validate_property_details_and_click_book_now_button_on_visalia() throws Exception {

		V.propertyDetailsandBookNowBtnVisalia();

	}

	@Then("User validate parking time and select parking type, then click proceed to checkout button\\(Visalia)")
	public void user_validate_parking_time_and_select_parking_type_then_click_proceed_to_checkout_button_visalia()
			throws Exception {

		V.proceedButtonVisalia();

	}

	@Then("User enter checkout details and card details on Visalia")
	public void user_enter_checkout_details_and_card_details_on_visalia() throws Exception {

		V.billingDetailVisalia();

	}

	@Then("User click pay button on Visalia")
	public void user_click_pay_button_on_visalia() throws Exception {

		V.payButtonVisalia();

	}

	@Then("User get Reservation confirmation id on Visalia")
	public void user_get_reservation_confirmation_id_on_visalia() throws Exception {

		V.confirmationIDVisalia();

	}

	@Given("User landing on the Parkroll homepage and enter location\\(manhattan)")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_manhattan() throws Exception {

		ManhattanMonthly = new ManhattanProperty_MonthlyBooking(driver);

		ManhattanMonthly.parkrollhomepagebtn();

		ManhattanMonthly.enterLocation();

	}

	@When("User enter arrive after and exit before date on Manhattan monthly parking")
	public void user_enter_arrive_after_and_exit_before_date_on_manhattan_monthly_parking() throws Exception {

		ManhattanMonthly.changeArrivalafterandExitbeforeDate();

	}

	@When("User click on courtyard edgewater nyc area book now button on Manhattan monthly parking")
	public void user_click_on_courtyard_edgewater_nyc_area_book_now_button_on_manhattan_monthly_parking()
			throws Exception {

		ManhattanMonthly.courtyardEdgeWaterBooknowBtn();

	}

	@When("User validate property details and click book now button on Manhattan monthly parking")
	public void user_validate_property_details_and_click_book_now_button_on_manhattan_monthly_parking()
			throws Exception {

		ManhattanMonthly.propertyDetailsandBookNowBtn();
	}

	@Then("User validate parking times and select parking type, then click proceed to checkout button on Manhattan monthly parking")
	public void user_validate_parking_times_and_select_parking_type_then_click_proceed_to_checkout_button_on_manhattan_monthly_parking()
			throws Exception {

		ManhattanMonthly.proceedButton();

	}

	@Then("User enter checkout details and card details of Manhattan monthly parking")
	public void user_enter_checkout_details_and_card_details_of_manhattan_monthly_parking() throws Exception {

		ManhattanMonthly.billingDetail();

	}

	@Then("User click pay button of Manhattan monthly parking")
	public void user_click_pay_button_of_manhattan_monthly_parking() throws Exception {

		ManhattanMonthly.payButton();

	}

	@Then("User get Reservation confirmation id of Manhattan monthly parking")
	public void user_get_reservation_confirmation_id_of_manhattan_monthly_parking() throws Exception {

		ManhattanMonthly.confirmationID();

	}

	@Given("User landing on the Parkroll homepage and enter location\\(LosAngeles)")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_los_angeles() throws Exception {

		LosAngelesMonthly = new LosAngelesProperty_MonthlyBooking(driver);

		LosAngelesMonthly.parkrollhomepagebtn();

		LosAngelesMonthly.enterLocation();
	}

	@When("User enter arrive after and exit before date on LosAngeles monthly parking")
	public void user_enter_arrive_after_and_exit_before_date_on_los_angeles_monthly_parking() throws Exception {

		LosAngelesMonthly.changeArrivalafterandExitbeforeDate();

	}

	@When("User click on hotel figuero book now button on LosAngeles monthly parking")
	public void user_click_on_hotel_figuero_book_now_button_on_los_angeles_monthly_parking() throws Exception {

		LosAngelesMonthly.hotelfigueroaBooknowBtn();

	}

	@When("User validate property details and click book now button on LosAngeles monthly parking")
	public void user_validate_property_details_and_click_book_now_button_on_los_angeles_monthly_parking()
			throws Exception {

		LosAngelesMonthly.propertyDetailsandBookNowBtn();

	}

	@Then("User validate parking times and select parking type, then click proceed to checkout button on LosAngeles monthly parking")
	public void user_validate_parking_times_and_select_parking_type_then_click_proceed_to_checkout_button_on_los_angeles_monthly_parking()
			throws Exception {

		LosAngelesMonthly.proceedButton();

	}

	@Then("User enter checkout details and card details of LosAngeles monthly parking")
	public void user_enter_checkout_details_and_card_details_of_los_angeles_monthly_parking() throws Exception {

		LosAngelesMonthly.billingDetail();

	}

	@Then("User click pay button of LosAngeles monthly parking")
	public void user_click_pay_button_of_los_angeles_monthly_parking() throws Exception {

		LosAngelesMonthly.payButton();

	}

	@Then("User get Reservation confirmation id of LosAngeles monthly parking")
	public void user_get_reservation_confirmation_id_of_los_angeles_monthly_parking() throws Exception {

		LosAngelesMonthly.confirmationID();

	}

	@Given("User landing on the Parkroll homepage and enter location\\(LAX)")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_lax() throws Exception {

		LaxMonthly = new LaxProperty_MonthlyBooking(driver);

		LaxMonthly.parkrollhomepagebtn();

		LaxMonthly.enterLocation();

	}

	@When("User enter arrive after and exit before date on LAX monthly parking")
	public void user_enter_arrive_after_and_exit_before_date_on_lax_monthly_parking() throws Exception {

		LaxMonthly.changeArrivalafterandExitbeforeDate();

	}

	@When("User click on ac hotel by marriott book now button on LAX monthly parking")
	public void user_click_on_ac_hotel_by_marriott_book_now_button_on_lax_monthly_parking() throws Exception {

		LaxMonthly.achotelbymarriottBooknowBtn();

	}

	@When("User validate property details and click book now button on LAX monthly parking")
	public void user_validate_property_details_and_click_book_now_button_on_lax_monthly_parking() throws Exception {

		LaxMonthly.propertyDetailsandBookNowBtn();

	}

	@Then("User validate parking times and select parking type, then click proceed to checkout button on LAX monthly parking")
	public void user_validate_parking_times_and_select_parking_type_then_click_proceed_to_checkout_button_on_lax_monthly_parking()
			throws Exception {

		LaxMonthly.proceedButton();

	}

	@Then("User enter checkout details and card details of LAX monthly parking")
	public void user_enter_checkout_details_and_card_details_of_lax_monthly_parking() throws Exception {

		LaxMonthly.billingDetail();

	}

	@Then("User click pay button of LAX monthly parking")
	public void user_click_pay_button_of_lax_monthly_parking() throws Exception {

		LaxMonthly.payButton();

	}

	@Then("User get Reservation confirmation id of LAX monthly parking")
	public void user_get_reservation_confirmation_id_of_lax_monthly_parking() throws Exception {

		LaxMonthly.confirmationID();

	}

//	Pasadena monthly parking

	@Given("User landing on the Parkroll homepage and enter location on Pasadena monthly parking")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_on_pasadena_monthly_parking()
			throws Exception {

		PasadenaMonthly = new PasadenaProperty_MonthlyBooking(driver);

		PasadenaMonthly.parkrollhomepagebtn();

		PasadenaMonthly.enterLocation();

	}

	@When("User enter arrive after and exit before date on Pasadena monthly parking")
	public void user_enter_arrive_after_and_exit_before_date_on_pasadena_monthly_parking() throws Exception {

		PasadenaMonthly.changeArrivalafterandExitbeforeDate();

	}

	@When("User click on Colorado Blvd Pasadena book now button on Pasadena monthly parking")
	public void user_click_on_colorado_blvd_pasadena_book_now_button_on_pasadena_monthly_parking() throws Exception {

		PasadenaMonthly.ColoradoBlvdPasadenaBooknowBtn();

	}

	@When("User validate property details and click book now button on Pasadena monthly parking")
	public void user_validate_property_details_and_click_book_now_button_on_pasadena_monthly_parking()
			throws Exception {

		PasadenaMonthly.propertyDetailsandBookNowBtn();

	}

	@Then("User validate parking times and select parking type, then click proceed to checkout button on Pasadena monthly parking")
	public void user_validate_parking_times_and_select_parking_type_then_click_proceed_to_checkout_button_on_pasadena_monthly_parking()
			throws Exception {

		PasadenaMonthly.proceedButton();

	}

	@Then("User enter checkout details and card details of Pasadena monthly parking")
	public void user_enter_checkout_details_and_card_details_of_pasadena_monthly_parking() throws Exception {

		PasadenaMonthly.billingDetail();

	}

	@Then("User click pay button of Pasadena monthly parking")
	public void user_click_pay_button_of_pasadena_monthly_parking() throws Exception {

		PasadenaMonthly.payButton();

	}

	@Then("User get Reservation confirmation id of Pasadena monthly parking")
	public void user_get_reservation_confirmation_id_of_pasadena_monthly_parking() throws Exception {

		PasadenaMonthly.confirmationID();

	}

//	Weehawken  Monthly Booking

	@Given("User landing on the Parkroll homepage and enter location on Weehawken monthly parking")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_on_weehawken_monthly_parking()
			throws Exception {

		WeehawkenMonthly = new WeehawkenProperty_MonthlyBooking(driver);

		WeehawkenMonthly.parkrollhomepagebtn();

		WeehawkenMonthly.enterLocation();

	}

	@When("User enter arrive after and exit before date on Weehawken monthly parking")
	public void user_enter_arrive_after_and_exit_before_date_on_weehawken_monthly_parking() throws Exception {

		WeehawkenMonthly.changeArrivalafterandExitbeforeDate();

	}

	@When("User click on Gateway Park Ave Park Avenue Weehawken NJ book now button on Weehawken monthly parking")
	public void user_click_on_gateway_park_ave_park_avenue_weehawken_nj_book_now_button_on_weehawken_monthly_parking()
			throws Exception {

		WeehawkenMonthly.GatewayParkAveParkAvenueWeehawkenNJBooknowBtn();

	}

	@When("User validate property details and click book now button on Weehawken monthly parking")
	public void user_validate_property_details_and_click_book_now_button_on_weehawken_monthly_parking()
			throws Exception {

		WeehawkenMonthly.propertyDetailsandBookNowBtn();

	}

	@Then("User validate parking times and select parking type, then click proceed to checkout button on Weehawken monthly parking")
	public void user_validate_parking_times_and_select_parking_type_then_click_proceed_to_checkout_button_on_weehawken_monthly_parking()
			throws Exception {

		WeehawkenMonthly.proceedButton();

	}

	@Then("User enter checkout details and card details of Weehawken monthly parking")
	public void user_enter_checkout_details_and_card_details_of_weehawken_monthly_parking() throws Exception {

		WeehawkenMonthly.billingDetail();

	}

	@Then("User click pay button of Weehawken monthly parking")
	public void user_click_pay_button_of_weehawken_monthly_parking() throws Exception {

		WeehawkenMonthly.payButton();

	}

	@Then("User get Reservation confirmation id of Weehawken monthly parking")
	public void user_get_reservation_confirmation_id_of_weehawken_monthly_parking() throws Exception {

		WeehawkenMonthly.confirmationID();

	}

//	NewYork monthly parking

	@Given("User landing on the Parkroll homepage and enter location on NewYork monthly parking")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_on_new_york_monthly_parking()
			throws Exception {

		NewyorkMonthly = new NewyorkProperty_MonthlyBooking(driver);

		NewyorkMonthly.parkrollhomepagebtn();

		NewyorkMonthly.enterLocation();

	}

	@When("User enter arrive after and exit before date on NewYork monthly parking")
	public void user_enter_arrive_after_and_exit_before_date_on_new_york_monthly_parking() throws Exception {

		NewyorkMonthly.changeArrivalafterandExitbeforeDate();

	}

	@When("User click on Gateway Park Ave Park Avenue Weehawken NJ book now button on NewYork monthly parking")
	public void user_click_on_gateway_park_ave_park_avenue_weehawken_nj_book_now_button_on_new_york_monthly_parking()
			throws Exception {

		NewyorkMonthly.GatewayParkAveParkAvenueWeehawkenNJBooknowBtn();

	}

	@When("User validate property details and click book now button on NewYork monthly parking")
	public void user_validate_property_details_and_click_book_now_button_on_new_york_monthly_parking()
			throws Exception {

		NewyorkMonthly.propertyDetailsandBookNowBtn();

	}

	@Then("User validate parking times and select parking type, then click proceed to checkout button on NewYork monthly parking")
	public void user_validate_parking_times_and_select_parking_type_then_click_proceed_to_checkout_button_on_new_york_monthly_parking()
			throws Exception {

		NewyorkMonthly.proceedButton();

	}

	@Then("User enter checkout details and card details of NewYork monthly parking")
	public void user_enter_checkout_details_and_card_details_of_new_york_monthly_parking() throws Exception {

		NewyorkMonthly.billingDetail();

	}

	@Then("User click pay button of NewYork monthly parking")
	public void user_click_pay_button_of_new_york_monthly_parking() throws Exception {

		NewyorkMonthly.payButton();

	}

	@Then("User get Reservation confirmation id of NewYork monthly parking")
	public void user_get_reservation_confirmation_id_of_new_york_monthly_parking() throws Exception {

		NewyorkMonthly.confirmationID();

	}

//	Visalia Monthly Parking

	@Given("User landing on the Parkroll homepage and enter location on Visalia monthly parking")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_on_visalia_monthly_parking() throws Exception {

		VisaliaMonthly = new VisaliaProperty_MonthlyBooking(driver);

		VisaliaMonthly.parkrollhomepagebtn();

		VisaliaMonthly.enterLocation();

	}

	@When("User enter arrive after and exit before date on Visalia monthly parking")
	public void user_enter_arrive_after_and_exit_before_date_on_visalia_monthly_parking() throws Exception {

		VisaliaMonthly.changeArrivalafterandExitbeforeDate();

	}

	@When("User click on Marriott Visalia at the Convention Center book now button on Visalia monthly parking")
	public void user_click_on_marriott_visalia_at_the_convention_center_book_now_button_on_visalia_monthly_parking()
			throws Exception {

		VisaliaMonthly.MarriottVisaliaattheConventionCenterBooknowBtn();

	}

	@When("User validate property details and click book now button on Visalia monthly parking")
	public void user_validate_property_details_and_click_book_now_button_on_visalia_monthly_parking() throws Exception {

		VisaliaMonthly.propertyDetailsandBookNowBtn();

	}

	@Then("User validate parking times and select parking type, then click proceed to checkout button on Visalia monthly parking")
	public void user_validate_parking_times_and_select_parking_type_then_click_proceed_to_checkout_button_on_visalia_monthly_parking()
			throws Exception {

		VisaliaMonthly.proceedButton();

	}

	@Then("User enter checkout details and card details of Visalia monthly parking")
	public void user_enter_checkout_details_and_card_details_of_visalia_monthly_parking() throws Exception {

		VisaliaMonthly.billingDetail();

	}

	@Then("User click pay button of Visalia monthly parking")
	public void user_click_pay_button_of_visalia_monthly_parking() throws Exception {

		VisaliaMonthly.payButton();

	}

	@Then("User get Reservation confirmation id of Visalia monthly parking")
	public void user_get_reservation_confirmation_id_of_visalia_monthly_parking() throws Exception {

		VisaliaMonthly.confirmationID();

	}

//	Manhattan Group Parking

	@Given("User landing on the Parkroll homepage and enter location of manhattan property Group parking")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_of_manhattan_property_group_parking()
			throws Exception {

		ManhattanGroup = new ManhattanProperty_GroupBooking(driver);

		ManhattanGroup.parkrollhomepagebtn();

		ManhattanGroup.enterLocation();

	}

	@When("User enter arrive after and exit before date on Manhattan Group parking")
	public void user_enter_arrive_after_and_exit_before_date_on_manhattan_group_parking() throws Exception {

		ManhattanGroup.changeArrivalafterandExitbeforeDate();

	}

	@When("User click on courtyard edgewater nyc area book now button on Manhattan Group parking")
	public void user_click_on_courtyard_edgewater_nyc_area_book_now_button_on_manhattan_group_parking()
			throws Exception {

		ManhattanGroup.courtyardEdgeWaterBooknowBtn();

	}

	@When("User validate property details, enter spots and click book now button on Manhattan Group parking")
	public void user_validate_property_details_enter_spots_and_click_book_now_button_on_manhattan_group_parking()
			throws Exception {

		ManhattanGroup.propertyDetailsandBookNowBtn();

		ManhattanGroup.enterSpots();

	}

	@Then("User validate parking times and select parking type, then click proceed to checkout button on Manhattan Group parking")
	public void user_validate_parking_times_and_select_parking_type_then_click_proceed_to_checkout_button_on_manhattan_group_parking()
			throws Exception {

		ManhattanGroup.proceedButton();

	}

	@Then("User enter checkout details and card details of Manhattan Group parking")
	public void user_enter_checkout_details_and_card_details_of_manhattan_group_parking() throws Exception {

		ManhattanGroup.billingDetail();

	}

	@Then("User click pay button of Manhattan Group parking")
	public void user_click_pay_button_of_manhattan_group_parking() throws Exception {

		ManhattanGroup.payButton();

	}

	@Then("User get Reservation confirmation id of Manhattan Group parking")
	public void user_get_reservation_confirmation_id_of_manhattan_group_parking() throws Exception {

		ManhattanGroup.confirmationID();

	}
	
	@Given("User landing on the Parkroll homepage and enter location of Los Angeles property Group parking")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_of_los_angeles_property_group_parking() throws Exception {

		LosangelesGroup	= new LosangelesPropperty_GroupBooking(driver);
		
		LosangelesGroup.parkrollhomepagebtn();
		
		LosangelesGroup.enterLocation();
		
	}
	@When("User enter arrive after and exit before date on Los Angeles Group parking")
	public void user_enter_arrive_after_and_exit_before_date_on_los_angeles_group_parking() throws Exception {

		LosangelesGroup.changeArrivalafterandExitbeforeDate();
	   
	}
	@When("User click hotel figueroa book now button on Los Angeles Group parking")
	public void user_click_hotel_figueroa_book_now_button_on_los_angeles_group_parking() throws Exception {

		LosangelesGroup.hotelfigueroaBooknowBtn();
	
	}
	@When("User validate property details, enter spots and click book now button on Los Angeles Group parking")
	public void user_validate_property_details_enter_spots_and_click_book_now_button_on_los_angeles_group_parking() throws Exception {
		
		LosangelesGroup.propertyDetailsandBookNowBtn();
		
		LosangelesGroup.enterSpots();
	   
	} 
	@Then("User validate parking times and select parking type, then click proceed to checkout button on Los Angeles Group parking")
	public void user_validate_parking_times_and_select_parking_type_then_click_proceed_to_checkout_button_on_los_angeles_group_parking() throws Exception {

		LosangelesGroup.proceedButton();
	   
	}
	@Then("User enter checkout details and card details of Los Angeles Group parking")
	public void user_enter_checkout_details_and_card_details_of_los_angeles_group_parking() throws Exception {

		LosangelesGroup.billingDetail();
	   
	}
	@Then("User click pay button of Los Angeles Group parking")
	public void user_click_pay_button_of_los_angeles_group_parking() throws Exception {

		LosangelesGroup.payButton();
	   
	}
	@Then("User get Reservation confirmation id of Los Angeles Group parking")
	public void user_get_reservation_confirmation_id_of_los_angeles_group_parking() throws Exception {

		LosangelesGroup.confirmationID();
	   
	}
	
	@Given("User landing on the Parkroll homepage and enter location of lax property Group parking")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_of_lax_property_group_parking() throws Exception {

		LaxGroup = new LaxProperty_GroupBooking(driver);
		
		LaxGroup.parkrollhomepagebtn();
		
		LaxGroup.enterLocation();
		
	}
	@When("User enter arrive after and exit before date on lax Group parking")
	public void user_enter_arrive_after_and_exit_before_date_on_lax_group_parking() throws Exception {

		LaxGroup.changeArrivalafterandExitbeforeDate();
	   
	}
	@When("User click on Sonesta LAX book now button on lax Group parking")
	public void user_click_on_sonesta_lax_book_now_button_on_lax_group_parking() throws Exception {

		LaxGroup.hotelfigueroaBooknowBtn();
	   
	}
	@When("User validate property details, enter spots and click book now button on lax Group parking")
	public void user_validate_property_details_enter_spots_and_click_book_now_button_on_lax_group_parking() throws Exception {

		LaxGroup.propertyDetailsandBookNowBtn();
		
		LaxGroup.enterSpots();
	   
	}
	@Then("User validate parking times and select parking type, then click proceed to checkout button on lax Group parking")
	public void user_validate_parking_times_and_select_parking_type_then_click_proceed_to_checkout_button_on_lax_group_parking() throws Exception {

		LaxGroup.proceedButton();
	   
	}
	@Then("User enter checkout details and card details of lax Group parking")
	public void user_enter_checkout_details_and_card_details_of_lax_group_parking() throws Exception {

		LaxGroup.billingDetail();
	   
	}
	@Then("User click pay button of lax Group parking")
	public void user_click_pay_button_of_lax_group_parking() throws Exception {

		LaxGroup.payButton();
	   
	}
	@Then("User get Reservation confirmation id of lax Group parking")
	public void user_get_reservation_confirmation_id_of_lax_group_parking() throws Exception {

		LaxGroup.confirmationID();
	   
	}
	@Given("User landing on the Parkroll homepage and enter location of Pasadena property Group parking")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_of_pasadena_property_group_parking() throws Exception {

		PasadenaGroup = new PasadenaProperty_GroupBooking(driver);
		
		PasadenaGroup.parkrollhomepagebtn();
		
		PasadenaGroup.enterLocation();
	   
	}
	@When("User enter arrive after and exit before date on Pasadena Group parking")
	public void user_enter_arrive_after_and_exit_before_date_on_pasadena_group_parking() throws Exception {

		PasadenaGroup.changeArrivalafterandExitbeforeDate();
	   
	}
	@When("User click on E Colorado Blvd Pasadena book now button on Pasadena Group parking")
	public void user_click_on_e_colorado_blvd_pasadena_book_now_button_on_pasadena_group_parking() throws Exception {

		PasadenaGroup.EColoradoBlvdPasadenaBooknowBtn();
		
	}
	@When("User validate property details, enter spots and click book now button on Pasadena Group parking")
	public void user_validate_property_details_enter_spots_and_click_book_now_button_on_pasadena_group_parking() throws Exception {

		PasadenaGroup.propertyDetailsandBookNowBtn();
		
		PasadenaGroup.enterSpots();
	   
	}
	@Then("User validate parking times and select parking type, then click proceed to checkout button on Pasadena Group parking")
	public void user_validate_parking_times_and_select_parking_type_then_click_proceed_to_checkout_button_on_pasadena_group_parking() throws Exception {

		PasadenaGroup.proceedButton();
	   
	}
	@Then("User enter checkout details and card details of Pasadena Group parking")
	public void user_enter_checkout_details_and_card_details_of_pasadena_group_parking() throws Exception {

		PasadenaGroup.billingDetail();
	   
	}
	@Then("User click pay button of Pasadena Group parking")
	public void user_click_pay_button_of_pasadena_group_parking() throws Exception {

		PasadenaGroup.payButton();
	   
	}
	@Then("User get Reservation confirmation id of Pasadena Group parking")
	public void user_get_reservation_confirmation_id_of_pasadena_group_parking() throws Exception {

		PasadenaGroup.confirmationID();
	   
	}
	@Given("User landing on the Parkroll homepage and enter location of Weehawken property Group parking")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_of_weehawken_property_group_parking() throws Exception {

		WeehawkenGroup = new WeehawkenProperty_GroupBooking(driver);
		
		WeehawkenGroup.parkrollhomepagebtn();
		
		WeehawkenGroup.enterLocation();
	   
	}
	@When("User enter arrive after and exit before date on Weehawken Group parking")
	public void user_enter_arrive_after_and_exit_before_date_on_weehawken_group_parking() throws Exception {

		
		WeehawkenGroup.changeArrivalafterandExitbeforeDate();
	   
	}
	@When("User click on COURTYARD EDGEWATER NYC AREA book now button on Weehawken Group parking")
	public void user_click_on_courtyard_edgewater_nyc_area_book_now_button_on_weehawken_group_parking() throws Exception {

		WeehawkenGroup.COURTYARDEDGEWATERNYCAREABooknowBtn();
		
	}
	@When("User validate property details, enter spots and click book now button on Weehawken Group parking")
	public void user_validate_property_details_enter_spots_and_click_book_now_button_on_weehawken_group_parking() throws Exception {

		WeehawkenGroup.propertyDetailsandBookNowBtn();
		
		WeehawkenGroup.enterSpots();
	   
	}
	@Then("User validate parking times and select parking type, then click proceed to checkout button on Weehawken Group parking")
	public void user_validate_parking_times_and_select_parking_type_then_click_proceed_to_checkout_button_on_weehawken_group_parking() throws Exception {

		WeehawkenGroup.proceedButton();
	   
	}
	@Then("User enter checkout details and card details of Weehawken Group parking")
	public void user_enter_checkout_details_and_card_details_of_weehawken_group_parking() throws Exception {

		WeehawkenGroup.billingDetail();
	   
	}
	@Then("User click pay button of Weehawken Group parking")
	public void user_click_pay_button_of_weehawken_group_parking() throws Exception {

		WeehawkenGroup.payButton();
	   
	}
	@Then("User get Reservation confirmation id of Weehawken Group parking")
	public void user_get_reservation_confirmation_id_of_weehawken_group_parking() throws Exception {

		WeehawkenGroup.confirmationID();
	   
	}
	@Given("User landing on the Parkroll homepage and enter location of Mcikansas property Group parking")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_of_mcikansas_property_group_parking() throws Exception {

		McikansasGroup = new McikansasProperty_GroupBooking(driver);
		
		McikansasGroup.parkrollhomepagebtn();
		
		McikansasGroup.enterLocation();
	   
	}
	@When("User enter arrive after and exit before date on Mcikansas Group parking")
	public void user_enter_arrive_after_and_exit_before_date_on_mcikansas_group_parking() throws Exception {

		McikansasGroup.changeArrivalafterandExitbeforeDate();
	   
	}
	@When("User click on Hilton Kansas City Airport book now button on Mcikansas Group parking")
	public void user_click_on_hilton_kansas_city_airport_book_now_button_on_mcikansas_group_parking() throws Exception {

		McikansasGroup.HiltonKansasCityAirportBooknowBtn();
	
	}
	@When("User validate property details, enter spots and click book now button on Mcikansas Group parking")
	public void user_validate_property_details_enter_spots_and_click_book_now_button_on_mcikansas_group_parking() throws Exception {

		McikansasGroup.propertyDetailsandBookNowBtn();
		
		McikansasGroup.enterSpots();
	   
	}
	@Then("User validate parking times and select parking type, then click proceed to checkout button on Mcikansas Group parking")
	public void user_validate_parking_times_and_select_parking_type_then_click_proceed_to_checkout_button_on_mcikansas_group_parking() throws Exception {

		McikansasGroup.proceedButton();
	   
	}
	@Then("User enter checkout details and card details of Mcikansas Group parking")
	public void user_enter_checkout_details_and_card_details_of_mcikansas_group_parking() throws Exception {

		McikansasGroup.billingDetail();
	   
	}
	@Then("User click pay button of Mcikansas Group parking")
	public void user_click_pay_button_of_mcikansas_group_parking() throws Exception {

		McikansasGroup.payButton();
	   
	}
	@Then("User get Reservation confirmation id of Mcikansas Group parking")
	public void user_get_reservation_confirmation_id_of_mcikansas_group_parking() throws Exception {

		McikansasGroup.confirmationID();
	   
	}
	@Given("User landing on the Parkroll homepage and enter location of Visalia property Group parking")
	public void user_landing_on_the_parkroll_homepage_and_enter_location_of_visalia_property_group_parking() throws Exception {

		VisaliaGroup = new VisaliaProperty_GroupBooking(driver);
		
		VisaliaGroup.parkrollhomepagebtn();
		
		VisaliaGroup.enterLocation();
	   
	}
	@When("User enter arrive after and exit before date on Visalia Group parking")
	public void user_enter_arrive_after_and_exit_before_date_on_visalia_group_parking() throws Exception {

		VisaliaGroup.changeArrivalafterandExitbeforeDate();
		
	}
	@When("User click on Marriott Visalia at the Convention Center book now button on Visalia Group parking")
	public void user_click_on_marriott_visalia_at_the_convention_center_book_now_button_on_visalia_group_parking() throws Exception {

		VisaliaGroup.MarriottVisaliaattheConventionCentertBooknowBtn();
	   
	}
	@When("User validate property details, enter spots and click book now button on Visalia Group parking")
	public void user_validate_property_details_enter_spots_and_click_book_now_button_on_visalia_group_parking() throws Exception {

		VisaliaGroup.propertyDetailsandBookNowBtn();
		
		VisaliaGroup.enterSpots();
	   
	}
	@Then("User validate parking times and select parking type, then click proceed to checkout button on Visalia Group parking")
	public void user_validate_parking_times_and_select_parking_type_then_click_proceed_to_checkout_button_on_visalia_group_parking() throws Exception {

		VisaliaGroup.proceedButton();
	   
	}
	@Then("User enter checkout details and card details of Visalia Group parking")
	public void user_enter_checkout_details_and_card_details_of_visalia_group_parking() throws Exception {

		VisaliaGroup.billingDetail();
	   
	}
	@Then("User click pay button of Visalia Group parking")
	public void user_click_pay_button_of_visalia_group_parking() throws Exception {

		VisaliaGroup.payButton();
	   
	}
	@Then("User get Reservation confirmation id of Visalia Group parking")
	public void user_get_reservation_confirmation_id_of_visalia_group_parking() throws Exception {

		VisaliaGroup.confirmationID();
	   
	}
	@Given("User click on the extend parking button in header")
	public void user_click_on_the_extend_parking_button_in_header() throws Exception {

		ExtendParking = new ExtendParking(driver);
	   
		ExtendParking.ExtendParkingBtn();
		
	}
	@Given("User enter valid data for extend parking")
	public void user_enter_valid_data_for_extend_parking() throws Exception {

		ExtendParking.EnterDataforExtendPaeking();
	   
	}
	@When("User click on the extend parking button")
	public void user_click_on_the_extend_parking_button() throws Exception {

		ExtendParking.ClickExtendParkingBtn();
	   
	}
	@When("User enter valid billing details and click on proceed on pay button")
	public void user_enter_valid_billing_details_and_click_on_proceed_on_pay_button() throws Exception {

		ExtendParking.BillingDetailsAndPreceedOnPayBtn();
	   
	}
	@When("User enter billing details and click on pay now button")
	public void user_enter_billing_details_and_click_on_pay_now_button() throws Exception {

		ExtendParking.BillingDetailsAndPayNowBtn();
	   
	}
	@Then("User get confirmation id for extend parking")
	public void user_get_confirmation_id_for_extend_parking() throws Exception {

		ExtendParking.GetConfirmationId();
	   
	}
	@Given("Validate the Frequently Asked Questions heading")
	public void validate_the_frequently_asked_questions_heading() throws Exception {
	    
		howitworks = new HowitworksPageObject(driver);
		
		howitworks.howItWorkBtn();
	    
	}
	@Given("Validate Frequently Asked Questions")
	public void validate_frequently_asked_questions() throws Exception {
	    
		howitworks.validatefrequencyaskedquestion();
	    
		howitworks.validatefrequencyaskedquestionFAQ();
	}
	@When("Validate Pricing Questions")
	public void validate_pricing_questions() throws Exception {
		
		howitworks.validatePricing();
	    
	}
	@When("Validate What is ParkRoll? Questions")
	public void validate_what_is_park_roll_questions() throws Exception {
	    
		howitworks.validateWhatisParkRoll();
	    
	}
	@When("Validate Reservations Questions")
	public void validate_reservations_questions() throws Exception {
	    
		howitworks.validateReservations();
	    
	}
	@Then("Validate Parking Pass Questions")
	public void validate_parking_pass_questions() throws Exception {
		
		howitworks.validateParkingPass();
	    
	}
	@Then("Validate Accounting\\/Billing")
	public void validate_accounting_billing() throws Exception {
	    
		howitworks.validateAccountingBilling();
		
	}
	@Then("Validate Rent your Parking Space")
	public void validate_rent_your_parking_space() throws Exception {
		
		howitworks.validateRentyourParkingSpace();
	    
	}
	@Then("Validate Group Reservations")
	public void validate_group_reservations() throws Exception {
	    
		howitworks.validateGroupReservations();
	    
	}
	@Given("Validate the PARKING RENTALS heading")
	public void validate_the_parking_rentals_heading() throws Exception {
	    
		parkingrentals = new ParkingRentals(driver);
		
		parkingrentals.parkingRental();
	    
	}
	@Given("User click on start here button")
	public void user_click_on_start_here_button() throws Exception {
	    
		parkingrentals.startherebutton();
	    
	}
	@When("Validate Highlights heading and below paragraphs")
	public void validate_highlights_heading_and_below_paragraphs() throws Exception {
	    
		parkingrentals.Highlightsheadingandbelowparagraphs();
	    
	}
	@When("User enter details and click submit button")
	public void user_enter_details_and_click_submit_button() throws Exception {
		
		parkingrentals.enter_details();
		
	}
	@When("Validate registered successfully popup")
	public void validate_registered_successfully_popup() throws Exception {
		
		parkingrentals.successfulpopup();
	    
	}
	
	@Given("Validate the User land on my order page")
	public void validate_the_user_land_on_my_order_page() throws Exception {
	    
		orders = new MyOrders(driver);
		
		orders.landingPage();
	    
	}
	@Given("User search booking order")
	public void user_search_booking_order() throws Exception {
	    
		orders.searchbookingorder();
	    
	}
	@When("User click cancel button")
	public void user_click_cancel_button() throws Exception {
	    
		orders.cancelButton();
	    
	}
	@When("User click logout button")
	public void user_click_logout_button() throws Exception {
	    
		orders.logoutButton();
	    
	}
	@Given("Validate the User land on Contact us page")
	public void validate_the_user_land_on_contact_us_page() throws Exception {
	    
		ContactUs = new ContactUs(driver);
		
		ContactUs.Contactuspage();
	    
	}
	@Given("User enter user information")
	public void user_enter_user_information() throws Exception {
	    
		ContactUs.userinformation();
	    
	}
	@When("User click submit button")
	public void user_click_submit_button() throws Exception {
	    
		ContactUs.submitbutton();
	    
	}
	@Given("User click our story button and land our story page")
	public void user_click_our_story_button_and_land_our_story_page() throws Exception {

		StaticPage = new StaticPage(driver);
		
		StaticPage.ourstorybutton();
	    
	}
	@Given("User click Terms and Conditions button and land Terms and Conditions page")
	public void user_click_terms_and_conditions_button_and_land_terms_and_conditions_page() throws Exception {

		StaticPage.TermsandConditionsbutton();
	    
	}
	@When("User click Privacy Policy button and land Privacy Policy page")
	public void user_click_privacy_policy_button_and_land_privacy_policy_page() throws Exception {

		StaticPage.PrivacyPolicybutton();
	    
	}

}
