package org.pom;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

public class WNTYVendors extends BaseClass{
	
	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='Administration']")
	public WebElement AdministrationDrpDwn;

	@FindBy(xpath = "(//a[text()='WNTY Vendors'])[2]")
	public WebElement WNTYVendors;

	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement add_WNTYVendors;

	@FindBy(xpath = "//mat-label[text()='Property ']/../../..//mat-select//div//div//div")
	public WebElement Property_DrpDwn;

	@FindBy(xpath = "//input[@placeholder='WNTY Vendor Name']")
	public WebElement WNTY_Vendor_Name;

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

	@FindBy(xpath = "//div[@aria-label='WNTY Vendor added successfully']")
	public WebElement WNTYVendors_Added_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex. WNTY Vendor Name']")
	public WebElement Search_box;

	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;

	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;

	@FindBy(xpath = "//div[@aria-label='WNTY Vendor updated successfully']")
	public WebElement WNTYVendors_updated_SuccessMsg;

	@FindBy(xpath = "//span[contains(text(),'Filter')]")
	public WebElement Filter_Btn;

	@FindBy(xpath = "//span[text()='Clear Filter']")
	public WebElement Clear_btn;

	WebDriverWait wait = new WebDriverWait(driver, 10);

	public WNTYVendors(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void navigate_to_WNTYVendors_page() throws Exception {
		normalwait(3000);
		elementClick(AdministrationDrpDwn);
		elementClick(WNTYVendors);
	}

	public void click_on_add_button() throws Exception {

		normalwait(5000);
		elementClick(add_WNTYVendors);

	}

	public void enter_the_mandatory_fields_WNTYVendors_page() throws Exception {

		normalwait(3000);
		Select_DrpDwn(Property_DrpDwn, "HAMPTON INN WEST SPRINGFIELD");
		elementSendKeys(WNTY_Vendor_Name, "Tanvikas");
		elementSendKeys(Registration_Code, "12345");
		elementSendKeys(Email, "sr15@gmail.com");
		elementSendKeys(Phone_Number, "9876543217");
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

	public void submit_button_WNTYVendors_page() throws Exception {

		normalwait(5000);
		elementClick(SubmitButton);

	}

	public void WNTYVendors_added_successfully_message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(WNTYVendors_Added_SuccessMsg));
		Assert.assertTrue(WNTYVendors_Added_SuccessMsg.isDisplayed());
		System.out.println(" service_map Added successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();

	}

	public void search_the_WNTYVendors() throws Exception {

		normalwait(5000);
		elementSendKeys(Search_box, "Tanvikas");

	}

	public void edit_option_WNTYVendors_page() throws Exception {

		elementClick(select_DrpDwn);
		elementClick(edit_DrpDwn);
	}

	public void edit_the_fields_WNTYVendors_page() throws Exception {

		normalwait(3000);
		Select_DrpDwn(status, "Inactive");
	}

	public void click_on_submit_button_WNTYVendors_page() throws Exception {

		normalwait(3000);
		elementClick(SubmitButton);
	}

	public void WNTYVendors_updated_successfully_message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(WNTYVendors_updated_SuccessMsg));
		Assert.assertTrue(WNTYVendors_updated_SuccessMsg.isDisplayed());
		System.out.println(" service_map Updated successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();
	}

	public void filter_button_serviceWNTYVendors_page() throws Exception {

		normalwait(3000);
		elementClick(Filter_Btn);
	}

	public void give_the_required_details() throws Exception {

		normalwait(3000);
		Select_DrpDwn(Property_DrpDwn, "HAMPTON INN WEST SPRINGFIELD");

	}

	public void click_on_clear_filter_serviceWNTYVendors_page() throws Exception {

		normalwait(3000);
		actionClickElement(Clear_btn);
		Robot rob = new Robot();
        rob.keyPress(KeyEvent.VK_ESCAPE);
        rob.keyRelease(KeyEvent.VK_ESCAPE); 
		
		closeBrowser();
	}
	
	
	
}
