package org.pom;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.baseclass.BaseClass;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import junit.framework.Assert;

public class admin extends BaseClass {

	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='Administration']")
	public WebElement AdministrationDrpDwn;

	@FindBy(xpath = "(//a[text()='Users'])[2]")
	public WebElement Users;

	@FindBy(xpath = "(//a[text()='Roles'])[2]")
	public WebElement Roles;

	@FindBy(xpath = "(//a[text()='Permissions'])[2]")
	public WebElement permission;

	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement addUser;

	@FindBy(xpath = "//input[@placeholder='First Name']")
	public WebElement User_firstname;

	@FindBy(xpath = "//input[@placeholder='Last Name']")
	public WebElement User_Lastname;

	@FindBy(xpath = "//input[@placeholder='Email']")
	public WebElement User_Email;

	@FindBy(xpath = "//mat-label[text()='Property ']/../../..//mat-select//div//div//div")
	public WebElement User_PropertyDrpDwn;

	@FindBy(xpath = "//mat-label[text()='Role ']/../../..//mat-select")
	public WebElement User_RoleDrpDwn;

	@FindBy(xpath = "//input[@id='mat-input-6']")
	public WebElement User_PhoneNumber;

	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement status;

	@FindBy(xpath = "//*[@id=\"mat-option-25\"]/span")
	public WebElement activeStatus;

	@FindBy(xpath = "//div[text()='Yes']")
	public WebElement Yes_radioBtn;

	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement SubmitButton;

	@FindBy(xpath = "//div[@aria-label='User added successfully']")
	public WebElement User_Added_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex. Username']")
	public WebElement Search_box;

	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;

	@FindBy(xpath = "//div[@aria-label='User updated successfully']")
	public WebElement User_Updated_SuccessMsg;

	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;

	@FindBy(xpath = "//mat-icon[text()='autorenew']")
	public WebElement reset_Password_DrpDwn;

	@FindBy(xpath = "//div[@aria-label='User Password reseted successfully']")
	public WebElement reset_password_successfully;

	@FindBy(xpath = "//button[@class='mat-focus-indicator mat-raised-button mat-button-base']")
	public WebElement downloadFile;

	@FindBy(xpath = "//input[@placeholder='Role']")
	public WebElement Role;

	@FindBy(xpath = "//input[@placeholder='Description']")
	public WebElement Description;

	@FindBy(xpath = "//div[@aria-label='Role added successfully']")
	public WebElement role_Added_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex. Role']")
	public WebElement Search_Box;

	@FindBy(xpath = "//div[@aria-label='Role updated successfully']")
	public WebElement role_Updated_SuccessMsg;

	@FindBy(xpath = "//mat-label[text()='Module ']/../../..//mat-select")
	public WebElement module_DrpDwn;

	@FindBy(xpath = "//div[@aria-label='Permission added successfully']")
	public WebElement permission_added_SuccessMsg;

	@FindBy(xpath = "(//span[text()='Administration'])[3]")
	public WebElement module_dropdown;

	@FindBy(xpath = "//a[text()=' Asset Status']")
	public WebElement Asset_Status;

	@FindBy(id = "Rooms")
	public WebElement chkBox_Rooms;

	@FindBy(id = "Service Map")
	public WebElement chkBox_Service_Map;

	@FindBy(xpath = "//input[@placeholder='Status Name']")
	public WebElement Status_Name;

	@FindBy(xpath = "//mat-label[text()='Label Color ']/../../..//mat-select//div//div//div")
	public WebElement Label_DrpDwn;

	@FindBy(xpath = "//div[@aria-label='Role updated successfully']")
	public WebElement asset_status_Added_SuccessMs;

	@FindBy(xpath = "//input[@placeholder='Ex. Status Name']")
	public WebElement status_Search_box;
	
	@FindBy(xpath = "//div[@aria-label='Asset Status added successfully']")
	public WebElement asset_status_Added_SuccessMsg;

	WebDriverWait wait = new WebDriverWait(driver, 10);

	public admin(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void verify_adduser_successmsg() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(User_Added_SuccessMsg));
		Assert.assertTrue(User_Added_SuccessMsg.isDisplayed());
		System.out.println("User added successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();

	}

	public void click_on_add_button() throws Exception {

		elementClick(addUser);

	}

	public void Add_User() throws Exception {

		jsElementClick("//span[text()='Add ']");
		normalwait(5000);
		elementSendKeys(User_firstname, "Test79");
		elementSendKeys(User_Lastname, "puli");
		elementSendKeys(User_Email, "test124@gmail.com");
		Select_DrpDwn(User_RoleDrpDwn, "Engineer");
		Select_DrpDwn(User_PropertyDrpDwn, "HILTON FORT WAYNE");


		Robot rob = new Robot();
		rob.keyPress(KeyEvent.VK_TAB);
		rob.keyRelease(KeyEvent.VK_TAB);

		normalwait(5000);
		elementSendKeys(User_PhoneNumber, "8919172548");
		Select_DrpDwn(status, "Active");

		elementClick(Yes_radioBtn);
		elementClick(SubmitButton);
	}

	public void navigate_to_AdminUsers() throws Exception {
		normalwait(3000);
		elementClick(AdministrationDrpDwn);
		elementClick(Users);

	}

	public void search_Add_User() throws Exception {


		elementSendKeys(Search_box, "test124@gmail.com");

	}

	public void edit_Option() throws Exception {

		elementClick(select_DrpDwn);
		elementClick(edit_DrpDwn);

	}

	public void edit_the_fields() throws Exception {

		normalwait(3000);
		Select_DrpDwn(status, "Inactive");
	}

	public void submit_Btn() throws Exception {

		normalwait(5000);
		elementClick(SubmitButton);
	}

	public void updated_Successfully_Message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(User_Updated_SuccessMsg));
		Assert.assertTrue(User_Updated_SuccessMsg.isDisplayed());
		System.out.println(" User updated  successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();

	}

	public void reset_password() throws Exception {

		elementClick(select_DrpDwn);
		elementClick(reset_Password_DrpDwn);

	}

	public void password_reseted_successfully() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(reset_password_successfully));
		Assert.assertTrue(reset_password_successfully.isDisplayed());
		System.out.println(" reset password successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();

	}

	public void export_option() throws Exception {

		elementClick(downloadFile);

	}


	public void click_on_Roles_Page() throws Exception {
		normalwait(3000);
		elementClick(AdministrationDrpDwn);
		elementClick(Roles);

	}

	public void click_on_Add_Button() throws Exception {

		normalwait(3000);
		elementClick(addUser);

	}

	public void mandatory_Fields() throws Exception {

		normalwait(3000);
		elementClick(Role);
		elementSendKeys(Role, "Test348");
		normalwait(3000);
		elementClick(Description);
		elementSendKeys(Description, "BaseClass");
		normalwait(2000);
		Select_DrpDwn(status, "Active");
	}

	public void submit_Button() throws Exception {

		elementClick(SubmitButton);

	}

	public void role_Added_Successfully_Message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(role_Added_SuccessMsg));
		Assert.assertTrue(role_Added_SuccessMsg.isDisplayed());
		System.out.println(" role added  successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();

	}

	public void search_Role() throws Exception {


		elementSendKeys(Search_Box, "Test348" + Keys.ENTER);
		normalwait(5000);
		elementClick(select_DrpDwn);
		elementClick(edit_DrpDwn);
		normalwait(3000);
		Select_DrpDwn(status, "Inactive");
		normalwait(3000);
		elementClick(SubmitButton);

	}

	public void role_Updated_Successfully_Message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(role_Updated_SuccessMsg));
		Assert.assertTrue(role_Updated_SuccessMsg.isDisplayed());
		System.out.println(" role updated  successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();

	}

	public void permissions_Page() throws Exception {
		normalwait(5000);
		elementClick(AdministrationDrpDwn);
		elementClick(permission);

	}

	public void mandatory_Fields_Add_Permission() throws Exception {
		
		normalwait(3000);
		Select_DrpDwn(User_RoleDrpDwn, "Hr");
		normalwait(5000);
		jsElementClick("//mat-label[text()='Module ']");
		jsElementClick("(//span[text()='Administration'])[3]");
		normalwait(10000);
		elementClick(chkBox_Rooms);
		elementClick(chkBox_Service_Map);

	}

	public void submit_Button_clk() throws Exception {

		normalwait(5000);
		elementClick(SubmitButton);

	}

	public void permission_Added_Successfully_Message() throws Exception {
		normalwait(5000);
		wait.until(ExpectedConditions.visibilityOf(permission_added_SuccessMsg));
		Assert.assertTrue(permission_added_SuccessMsg.isDisplayed());
		System.out.println(" permission added successfully Msg Is  Displayed As Expected");
		normalwait(3000);
		screenShot();
				
	}
	
	
	

}
