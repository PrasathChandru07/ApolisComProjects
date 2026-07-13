package org.pom;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

public class Properties extends BaseClass {

	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='Administration']")
	public WebElement AdministrationDrpDwn;

	@FindBy(xpath = "(//a[text()='Properties'])[2]")
	public WebElement Properties;

	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement Add_btn;

	@FindBy(xpath = "//input[@placeholder='Property Name']")
	public WebElement Property_Name;

	@FindBy(xpath = "//input[@placeholder='Property ID']")
	public WebElement Property_Id;

	@FindBy(xpath = "//input[@placeholder='Contact Person']")
	public WebElement Contact_Person;

	@FindBy(xpath = "//input[@placeholder='Phone number']")
	public WebElement Phonenumber;

	@FindBy(xpath = "//input[@placeholder='Email']")
	public WebElement Email;

	@FindBy(xpath = "//input[@placeholder='Landline No']")
	public WebElement Landline_No;

	@FindBy(xpath = "//input[@placeholder='Web Address']")
	public WebElement Web_Address;

	@FindBy(xpath = "//input[@placeholder='Address']")
	public WebElement Address;

	@FindBy(xpath = "//input[@placeholder='Street']")
	public WebElement Street;

	@FindBy(xpath = "//input[@placeholder='City']")
	public WebElement City;

	@FindBy(xpath = "//input[@placeholder='State']")
	public WebElement State;

	@FindBy(xpath = "//input[@placeholder='Zip Code']")
	public WebElement Zipcode;

	@FindBy(xpath = "//input[@placeholder='Map']")
	public WebElement Map;

	@FindBy(xpath = "//input[@placeholder='Latitude']")
	public WebElement Latitude;

	@FindBy(xpath = "//input[@placeholder='Longitude']")
	public WebElement Longitude;

	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement status;

	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement SubmitButton;

	@FindBy(xpath = "//div[@aria-label='Properties added successfully']")
	public WebElement Properties_Added_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex. Property Name']")
	public WebElement Search_box;

	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;

	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;

	@FindBy(xpath = "//div[@aria-label='Properties updated successfully']")
	public WebElement Properties_Updated_SuccessMsg;

	WebDriverWait wait = new WebDriverWait(driver, 10);

	public Properties(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void navigate_to_properties() throws Exception {
		normalwait(3000);
		elementClick(AdministrationDrpDwn);
		elementClick(Properties);

	}

	public void click_on_add_btn() throws Exception {
		normalwait(2000);
		elementClick(Add_btn);
	}

	public void enter_Mandatory_Fields() throws Exception {

		elementSendKeys(Property_Name, "gold");
		elementSendKeys(Property_Id, "1234");
		elementSendKeys(Contact_Person, "lahari1");
		normalwait(3000);
		elementSendKeys(Phonenumber, "9875533216");
		elementSendKeys(Email, "srs20@gmail.com");
		elementSendKeys(Landline_No, "226636");
		normalwait(3000);
		elementSendKeys(Web_Address, "sree121");
		elementSendKeys(Address, "omrs");
		elementSendKeys(Street, "karappakam1");
		normalwait(3000);
		elementSendKeys(City, "chennai1");
		elementSendKeys(State, "tamilnadu1");
		elementSendKeys(Zipcode, "600018");
		normalwait(3000);
		elementSendKeys(Map, "testing1");
		elementSendKeys(Latitude, "209");
		elementSendKeys(Longitude, "604");

		normalwait(3000);
		Select_DrpDwn(status, "Active");
	}

	public void submit_Button() throws Exception {

		normalwait(5000);
		elementClick(SubmitButton);
	}

	public void properties_Added_Successfully_Message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(Properties_Added_SuccessMsg));
		Assert.assertTrue(Properties_Added_SuccessMsg.isDisplayed());
		System.out.println("Properties Added successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();
	}

	public void search_the_properties() throws Exception {

		normalwait(5000);
		elementSendKeys(Search_box, "gold");
	}

	public void edit_Option() throws Exception {

		elementClick(select_DrpDwn);
		elementClick(edit_DrpDwn);
	}

	public void edit_The_Fields() throws Exception {
		normalwait(5000);
//		elementClear(Property_Name);
//		normalwait(3000);
//
//		elementSendKeys(Property_Name, "maggi");

		Select_DrpDwn(status, "Inactive");
	}

	public void submit_Btn() throws Exception {

		normalwait(3000);
		elementClick(SubmitButton);
	}

	public void Properties_Updated_Successfully_Message() throws Exception {
		normalwait(3000);
		wait.until(ExpectedConditions.visibilityOf(Properties_Updated_SuccessMsg));
		Assert.assertTrue(Properties_Updated_SuccessMsg.isDisplayed());
		System.out.println("Properties Updated successfully Msg Is  Displayed As Expected");
		normalwait(3000);
		screenShot();
		
		closeBrowser();
		
	}

}
