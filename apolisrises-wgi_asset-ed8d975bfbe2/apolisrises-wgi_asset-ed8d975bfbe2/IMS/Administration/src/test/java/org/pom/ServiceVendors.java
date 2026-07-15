package org.pom;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.baseclass.BaseClass;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ServiceVendors extends BaseClass {
	
	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='Administration']")
	public WebElement AdministrationDrpDwn;

	@FindBy(xpath = "(//a[text()='Service Vendors'])[2]")
	public WebElement serviceVendors;

	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement add_serviceVendors;

	@FindBy(xpath = "//mat-label[text()='Property ']/../../..//mat-select//div//div//div")
	public WebElement Property_DrpDwn;

	@FindBy(xpath = "//input[@placeholder='Service Vendor Name']")
	public WebElement Service_Vendor_Name;

	@FindBy(xpath = "//input[@placeholder='Registration Code']")
	public WebElement Registration_Code;

	@FindBy(xpath = "//input[@placeholder='Contact Person']")
	public WebElement Contact_Person;

	@FindBy(xpath = "//input[@placeholder='Email']")
	public WebElement Email;

	@FindBy(xpath = "//input[@placeholder='Phone Number']")
	public WebElement Phone_Number;

	@FindBy(xpath = "//input[@placeholder='Address 1']")
	public WebElement Address_1;

	@FindBy(xpath = "//input[@placeholder='Address2']")
	public WebElement Address_2;

	@FindBy(xpath = "//input[@placeholder='City']")
	public WebElement City;

	@FindBy(xpath = "//input[@placeholder='State']")
	public WebElement State;

	@FindBy(xpath = "//input[@placeholder='Postal Code']")
	public WebElement Postal_Code;

	@FindBy(xpath = "//input[@placeholder='PAN No']")
	public WebElement PAN_No;

	@FindBy(xpath = "//input[@placeholder='VAT No']")
	public WebElement VAT_No;

	@FindBy(xpath = "//input[@placeholder='Fax']")
	public WebElement Fax;

	@FindBy(xpath = "//input[@placeholder='Description']")
	public WebElement Description;

	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement status;

	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement SubmitButton;

	@FindBy(xpath = "//div[@aria-label='Service Vendor added successfully']")
	public WebElement Servicevendor_Added_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex. Service Vendor Name']")
	public WebElement Search_box;

	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;

	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;

	@FindBy(xpath = "//div[@aria-label='Service Vendor updated successfully']")
	public WebElement serviceVendors_updated_SuccessMsg;

	@FindBy(xpath = "//span[contains(text(),'Filter')]")
	public WebElement Filter_Btn;

	@FindBy(xpath = "//span[text()='Clear Filter']")
	public WebElement Clear_btn;

	WebDriverWait wait = new WebDriverWait(driver, 10);

	public ServiceVendors(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void navigate_to_serviceVendors_page() throws Exception {
		normalwait(3000);
		elementClick(AdministrationDrpDwn);
		elementClick(serviceVendors);
	}

	public void click_on_add_button() throws Exception {

		normalwait(5000);
		elementClick(add_serviceVendors);

	}

	public void enter_the_mandatory_fields_serviceVendors_page() throws Exception {

		normalwait(3000);
		Select_DrpDwn(Property_DrpDwn, "HAMPTON INN WEST SPRINGFIELD");
		elementSendKeys(Service_Vendor_Name, "micro");
		elementSendKeys(Registration_Code, "12345");
		elementSendKeys(Email, "sr13@gmail.com");
		elementSendKeys(Phone_Number, "9876543219");
		elementSendKeys(Address_1, "omr");
		elementSendKeys(Address_2, "karappakam");
		elementSendKeys(City, "chennai");
		elementSendKeys(State, "tamilnadu");
		elementSendKeys(Postal_Code, "600019");
		elementSendKeys(PAN_No, "CHTxxxxx15H");
		elementSendKeys(VAT_No, "20xxxxxx258");
		elementSendKeys(Fax, "60");
		elementSendKeys(Description, "Nil");
		normalwait(3000);
		Select_DrpDwn(status, "Active");
	}

	public void submit_button_serviceVendors_page() throws Exception {

		normalwait(5000);
		elementClick(SubmitButton);

	}

	public void serviceVendors_added_successfully_message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(Servicevendor_Added_SuccessMsg));
		Assert.assertTrue(Servicevendor_Added_SuccessMsg.isDisplayed());
		System.out.println(" service_map Added successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();

	}

	public void search_the_serviceVendors() throws Exception {

		normalwait(5000);
		elementSendKeys(Search_box, "micro");

	}

	public void edit_option_serviceVendors_page() throws Exception {

		elementClick(select_DrpDwn);
		elementClick(edit_DrpDwn);
	}

	public void edit_the_fields_serviceVendors_page() throws Exception {

		normalwait(3000);
		Select_DrpDwn(status, "Inactive");
	}

	public void click_on_submit_button_serviceVendors_page() throws Exception {

		normalwait(3000);
		elementClick(SubmitButton);
	}

	public void serviceVendors_updated_successfully_message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(serviceVendors_updated_SuccessMsg));
		Assert.assertTrue(serviceVendors_updated_SuccessMsg.isDisplayed());
		System.out.println(" service_map Updated successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();
	}

	public void filter_button_serviceserviceVendors_page() throws Exception {

		normalwait(3000);
		elementClick(Filter_Btn);
	}

	public void give_the_required_details() throws Exception {

		normalwait(3000);
		Select_DrpDwn(Property_DrpDwn, "HILTON FORT WAYNE");

	}

	public void click_on_clear_filter_serviceserviceVendors_page() throws Exception {

		normalwait(3000);
		actionClickElement(Clear_btn);
		Robot rob = new Robot();
        rob.keyPress(KeyEvent.VK_ESCAPE);
        rob.keyRelease(KeyEvent.VK_ESCAPE); 
	}	

}
