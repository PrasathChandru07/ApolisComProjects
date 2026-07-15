package org.pageobject;

/*
* 
* Parkroll_BE_Sales.java created on 04-10-2023
* 
* @author ID-0942
* 
*/
import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Parkroll_BE_Sales extends FunctionalLibrary {

	@FindBy(xpath = "//a[text()=' Sales ']")
	public WebElement Sales;

	@FindBy(xpath = "//a[text()=' Property ']")
	public WebElement Property;

	@FindBy(xpath = "//a[text()=' Add']")
	public WebElement AddBtn;

	@FindBy(xpath = "//input[@placeholder='Property Name']")
	public WebElement PropertyName;

	@FindBy(xpath = "//input[@placeholder='Primary Contact Name']")
	public WebElement PrimaryContactName;

	@FindBy(xpath = "//input[@id='phone']")
	public WebElement phone;

	@FindBy(xpath = "//input[@placeholder='Email']")
	public WebElement Email;

	@FindBy(xpath = "//input[@placeholder='Landline Number']")
	public WebElement LandlineNumber;

	@FindBy(xpath = "//input[@placeholder='Street']")
	public WebElement Street;

	@FindBy(xpath = "//select[@placeholder='Country']")
	public WebElement Country;

	@FindBy(xpath = "//select[@placeholder='State']")
	public WebElement State;

	@FindBy(xpath = "//select[@placeholder='City']")
	public WebElement City;

	@FindBy(xpath = "//input[@placeholder='Zip']")
	public WebElement Zip;

	@FindBy(xpath = "//input[@placeholder='Web Address']")
	public WebElement WebAddress;

	@FindBy(xpath = "//textarea[@placeholder='Address']")
	public WebElement Address;

	@FindBy(xpath = "//div[5]//div[1]//div[1]//div[1]//ui-switch[1]//span[1]")
	public WebElement CoveredSelfParking;

	@FindBy(xpath = "//div[5]//div[2]//div[1]//div[1]//ui-switch[1]//span[1]//small[1]")
	public WebElement UnCoveredSelfParking;

	@FindBy(xpath = "//div[5]//div[3]//div[1]//div[1]//ui-switch[1]//span[1]")
	public WebElement CoveredValetParking;

	@FindBy(xpath = "//div[5]//div[4]//div[1]//div[1]//ui-switch[1]//span[1]")
	public WebElement UnCoveredValetParking;

	@FindBy(xpath = "//input[@placeholder='Amount $']")
	public WebElement AmountTxt1;

	@FindBy(xpath = "//input[@placeholder='Spots']")
	public WebElement SpotsTxt1;

	@FindBy(xpath = "(//input[@placeholder='Amount $'])[2]")
	public WebElement AmountTxt2;

	@FindBy(xpath = "(//input[@placeholder='Spots'])[2]")
	public WebElement SpotsTxt2;

	@FindBy(xpath = "(//input[@placeholder='Amount $'])[3]")
	public WebElement AmountTxt3;

	@FindBy(xpath = "(//input[@placeholder='Spots'])[3]")
	public WebElement SpotsTxt3;

	@FindBy(xpath = "(//input[@placeholder='Amount $'])[4]")
	public WebElement AmountTxt4;

	@FindBy(xpath = "(//input[@placeholder='Spots'])[4]")
	public WebElement SpotsTxt4;

	@FindBy(xpath = "//div[8]//div[1]//div[1]//div[1]//ui-switch[1]//span[1]")
	public WebElement EVChargingOversizeVehicle;

	@FindBy(xpath = "//div[8]//div[2]//div[1]//div[1]//ui-switch[1]//span[1]//small[1]")
	public WebElement CarWash;

	@FindBy(xpath = "//div[8]//div[3]//div[1]//div[1]//ui-switch[1]//span[1]")
	public WebElement EVCharging;

	@FindBy(xpath = "(//input[@placeholder='Rate $'])")
	public WebElement Rate1;

	@FindBy(xpath = "(//input[@placeholder='Rate $'])[2]")
	public WebElement Rate2;

	@FindBy(xpath = "(//input[@placeholder='Rate $'])[3]")
	public WebElement Rate3;
	
	@FindBy(xpath = "//div[11]//div[1]//ui-switch[1]//span[1]")
	public WebElement OnsiteStaff;
	
	@FindBy(xpath = "//div[11]//div[2]//ui-switch[1]//span[1]")
	public WebElement WheelchairAccessible;
	
	@FindBy(xpath = "//div[11]//div[3]//ui-switch[1]//span[1]")
	public WebElement CameraRecording;
	
	@FindBy(xpath = "//div[12]//ui-switch[1]//span[1]")
	public WebElement EVCharge;
	
	@FindBy(xpath = "//div[13]//ui-switch[1]//span[1]")
	public WebElement  Parkinglotsaresafeandsecure;
	
	@FindBy(xpath = "//div[14]//div[1]//ui-switch[1]//span[1]")
	public WebElement  Uber;
	
	@FindBy(xpath = "(//input[@formcontrolname='status'])[1]")
	public WebElement  UberX;
	
	@FindBy(xpath = "(//input[@formcontrolname='status'])[2]")
	public WebElement  Comfort;
	
	@FindBy(xpath = "//div[14]//div[2]//ui-switch[1]//span[1]//small[1]")
	public WebElement  Lyft;
	
	@FindBy(xpath = "(//input[@formcontrolname='status'])[4]")
	public WebElement  Lift;
	
	@FindBy(xpath = "//div[@class='col-6 col-sm-6 col-md-6 col-lg-3 col-xl-3 toggle-sec ng-star-inserted']//span[@class='switch switch-small']")
	public WebElement  Shuttle;
	
	@FindBy(xpath = "//input[@placeholder='Search Nearest Location']")
	public WebElement  Enteraddress;
	
	@FindBy(xpath = "//angular-editor[@id='editor1']//div[@class='angular-editor-textarea']")
	public WebElement  PropertyAccessHours;
	
	@FindBy(xpath = "//angular-editor[@id='editor3']//div[@class='angular-editor-textarea']")
	public WebElement  ThingsYouShouldKnow;
	
	@FindBy(xpath = "//angular-editor[@id='editor4']//div[@class='angular-editor-textarea']")
	public WebElement  Reviews;
	
	@FindBy(xpath = "//angular-editor[@id='editor5']//div[@class='angular-editor-textarea']")
	public WebElement  Location;
	
	@FindBy(xpath = "//angular-editor[@id='editor6']//div[@class='angular-editor-textarea']")
	public WebElement  HowToRedeem;
	
	@FindBy(xpath = "//angular-editor[@id='editor2']//div[@class='angular-editor-textarea']")
	public WebElement  Notes;
	
	@FindBy(xpath = "//div[@class='container-fluid bg-cls-light']//div[1]//div[1]//div[1]//label[1][1]//input[1]")
	public WebElement  CancellationAllowed;
	
	@FindBy(xpath = "//div[26]//div[1]//div[1]//div[1]//ui-switch[1]//span[1]")
	public WebElement  OtherFees;
	
	@FindBy(xpath = "//div[26]//div[3]//div[1]//div[1]//ui-switch[1]//span[1]//small[1]")
	public WebElement  CityTax;
	
	@FindBy(xpath = "//div[26]//div[5]//div[1]//div[1]//ui-switch[1]//span[1]")
	public WebElement  Tax;
	
	@FindBy(xpath = "//div[26]//div[7]//div[1]//div[1]//ui-switch[1]//span[1]")
	public WebElement  ACHOTELServiceCharge;
	
	@FindBy(xpath = "//div[26]//div[2]//div[1]//div[1]//ui-switch[1]//span[1]//small[1]")
	public WebElement  ServiceChargeTax;
	
	@FindBy(xpath = "//div[26]//div[4]//div[1]//div[1]//ui-switch[1]//span[1]")
	public WebElement  statetax;
	
	@FindBy(xpath = "//div[26]//div[6]//div[1]//div[1]//ui-switch[1]//span[1]")
	public WebElement  ReservationFee;
	
	@FindBy(xpath = "//input[@placeholder='Tax Amount (In %)']")
	public WebElement  TaxAmount;
	
	@FindBy(xpath = "/html[1]/body[1]/app-root[1]/app-admin-layout[1]/main[1]/div[1]/div[1]/div[1]/app-sales-property-add[1]/section[1]/form[1]/div[1]/div[26]/div[3]/div[1]/div[2]/input[1]")
	public WebElement  TaxAmount1;
	
	@FindBy(xpath = "/html/body/app-root/app-admin-layout/main/div/div/div/app-sales-property-add/section/form/div/div[26]/div[5]/div/div[2]/input")
	public WebElement  TaxAmount2;
	
	@FindBy(xpath = "//div[7]//div[1]//div[2]//input[1]")
	public WebElement  TaxAmount3;
	
	@FindBy(xpath = "/html/body/app-root/app-admin-layout/main/div/div/div/app-sales-property-add/section/form/div/div[26]/div[2]/div/div[2]/input")
	public WebElement  TaxAmount4;
	
	@FindBy(xpath = "/html/body/app-root/app-admin-layout/main/div/div/div/app-sales-property-add/section/form/div/div[26]/div[4]/div/div[2]/input")
	public WebElement  TaxAmount5;
	
	@FindBy(xpath = "//div[6]//div[1]//div[2]//input[1]")
	public WebElement  TaxAmount6;
	
	@FindBy(xpath = "//button[text()='Save']")
	public WebElement  SaveBtn;
	
	@FindBy(xpath = "//input[@placeholder='Search']")
	public WebElement  SearchTxt;
	
	@FindBy(xpath = "//table//tr[1]//td//i[@class='ri-edit-box-fill ri-lg']")
	public WebElement  EditBtn;

	@FindBy(xpath = "//textarea[@formcontrolname='notes']")
	public WebElement  notesTxt;
	
	@FindBy(xpath = "//button[@class='btn btn-success']")
	public WebElement  SubmitBtn;
	
	@FindBy(xpath = "//table//tr[1]//td//i[@class='ri-eye-line ri-lg']")
	public WebElement  ViewBtn;
	
	@FindBy(xpath = "//table//tr[1]//td//button[text()=' Select ']")
	public WebElement  SelectBtn;
	
	@FindBy(xpath = "//ul[@class='dropdown-menu stay-open pull-right show']//i[@class='ri-eye-fill']")
	public WebElement  ViewBttn;
	
	@FindBy(xpath = "//button[@aria-controls='dropdown-config']")
	public WebElement  FilterBtn;
	
	@FindBy(xpath = "(//select[@class='form-control ng-untouched ng-pristine ng-valid'])[1]")
	public WebElement  StateDrpdwn;
	
	@FindBy(xpath = "(//select[@class='form-control ng-untouched ng-pristine ng-valid'])[1]")
	public WebElement  CityDrpdwn;

	@FindBy(xpath = "(//select[@class='form-control ng-untouched ng-pristine ng-valid'])[1]")
	public WebElement  StatusDrpdwn;
	
	public WebDriver driver;

	public Parkroll_BE_Sales(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void landing_on_the_property_page() throws Exception {

		normalwait(3000);
		jsClick(Sales);

		jsClick(Property);

	}

	public void click_add_button() throws Exception {

		normalwait(3000);
		jsClick(AddBtn);

	}

	public void enter_basic_information() throws Exception {

		normalwait(3000);
		String Property = getData("Property basic informations", 1, 0);
		elementSendKeys(PropertyName, Property);

		String ContactName = getData("Property basic informations", 1, 1);
		elementSendKeys(PrimaryContactName, ContactName);

		String phoneNo = getData("Property basic informations", 1, 2);
		elementSendKeys(phone, phoneNo);

		String EmailId = getData("Property basic informations", 1, 3);
		elementSendKeys(Email, EmailId);

		String LandlineNo = getData("Property basic informations", 1, 4);
		elementSendKeys(LandlineNumber, LandlineNo);

		String StreetName = getData("Property basic informations", 1, 5);
		elementSendKeys(Street, StreetName);

		String ZipCode = getData("Property basic informations", 1, 6);
		elementSendKeys(Zip, ZipCode);

		String WebAds = getData("Property basic informations", 1, 7);
		elementSendKeys(WebAddress, WebAds);

		String Addresstxt = getData("Property basic informations", 1, 8);
		elementSendKeys(Address, Addresstxt);

		normalwait(1000);
		drpdwn(Country, "1");
		normalwait(1000);
		drpdwn(State, "13");
		normalwait(1000);
		drpdwn(City, "30");

	}

	public void click_required_parking_options() throws Exception {

		normalwait(1000);
		jsClick(CoveredSelfParking);
		elementSendKeys(AmountTxt1, "15.40");
		elementSendKeys(SpotsTxt1, "25");

		normalwait(1000);
		jsClick(UnCoveredSelfParking);
		elementSendKeys(AmountTxt2, "15.40");
		elementSendKeys(SpotsTxt2, "25");

		normalwait(1000);
		jsClick(CoveredValetParking);
		elementSendKeys(AmountTxt3, "15.40");
		elementSendKeys(SpotsTxt3, "25");

		normalwait(1000);
		jsClick(UnCoveredValetParking);
		elementSendKeys(AmountTxt4, "15.40");
		elementSendKeys(SpotsTxt4, "25");

	}

	public void click_required_services() throws Exception {

		normalwait(1000);
		jsClick(EVChargingOversizeVehicle);
		elementSendKeys(Rate1, "50");

		normalwait(1000);
		jsClick(CarWash);
		elementSendKeys(Rate2, "25");

		normalwait(1000);
		jsClick(EVCharging);
		elementSendKeys(Rate3, "30");

	}
	
	public void click_required_amenities() throws Exception {

		normalwait(1000);
		jsClick(OnsiteStaff);
		jsClick(WheelchairAccessible);
		jsClick(CameraRecording);
		jsClick(EVCharge);
		jsClick(Parkinglotsaresafeandsecure);
		
	}
	
	public void required_ride_options() throws Exception {

		normalwait(1000);
		jsClick(Uber);
		jsClick(UberX);
		jsClick(Comfort);
		
		jsClick(Lyft);
		jsClick(Lift);
		
		jsClick(Shuttle);
		
	}
	
	public void enter_locations() throws Exception {

		normalwait(1000);
		elementSendKeys(Enteraddress, "5331 Rexford Court, Montgomery AL 36116");
		
	}
	
	public void enter_other_details() throws Exception {

		normalwait(1000);
		String PropertyAccess = getData("Property basic informations", 1, 9);
		elementSendKeys(PropertyAccessHours, PropertyAccess);
		String ThingsYouKnow = getData("Property basic informations", 1, 10);
		elementSendKeys(ThingsYouShouldKnow, ThingsYouKnow);
		String Review = getData("Property basic informations", 1, 11);
		elementSendKeys(Reviews, Review);
		String Locationtxt = getData("Property basic informations", 1, 12);
		elementSendKeys(Location, Locationtxt);
		String Redeem = getData("Property basic informations", 1, 13);
		elementSendKeys(HowToRedeem, Redeem);
		String Note = getData("Property basic informations", 1, 14);
		elementSendKeys(Notes, Note);
		
	}

	public void enter_policies() throws Exception {

		jsClick(CancellationAllowed);
		
	}
	
	public void enter_taxes() throws Exception {

		normalwait(1000);
		jsClick(OtherFees);
		elementSendKeys(TaxAmount, "50");
		
		normalwait(1000);
		jsClick(CityTax);
		elementSendKeys(TaxAmount1, "50");

		normalwait(1000);
		jsClick(Tax);
		elementSendKeys(TaxAmount2, "50");

		normalwait(1000);
		jsClick(ACHOTELServiceCharge);
		elementSendKeys(TaxAmount3, "50");

		normalwait(1000);
		jsClick(ServiceChargeTax);
		elementSendKeys(TaxAmount4, "50");

		normalwait(1000);
		jsClick(statetax);
		elementSendKeys(TaxAmount5, "50");

		normalwait(1000);
		jsClick(ReservationFee);
		elementSendKeys(TaxAmount6, "50");
		
	}
	
	public void click_on_save_button() throws Exception {

		normalwait(1000);
		jsClick(SaveBtn);
		
	}
	
	public void search_the_property() throws Exception {

		normalwait(5000);
		elementSendKeys(SearchTxt, "Apolis");
		
	}
	
	public void adds_notes() throws Exception {

		normalwait(1000);
		jsClick(EditBtn);
		
		elementSendKeys(notesTxt, "Test");
		
		normalwait(1000);
		jsClick(SubmitBtn);
		
	}
	
	public void view_the_notes() throws Exception {

		normalwait(1000);
		jsClick(ViewBtn);
		
	}
	
	public void view_the_property() throws Exception {

		normalwait(3000);
		jsClick(SelectBtn);
		
		normalwait(5000);
		jsClick(ViewBttn);
		
		navigateBack();
		
	}
	
	public void click_on_filter_button() throws Exception {

		normalwait(5000);
		jsClick(FilterBtn);
		
	}
	
	public void filter_by_state_city_and_status() {

		normalwait(5000);
		drpdwn(StateDrpdwn, "13");
		normalwait(5000);
		drpdwn(CityDrpdwn, "30");
		normalwait(5000);
		drpdwn(StatusDrpdwn, "4");
		
	}
	
	
	
	
	
	
	
	
	
	
}
