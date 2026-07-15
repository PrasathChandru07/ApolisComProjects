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

public class Locations extends BaseClass {

	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='Administration']")
	public WebElement AdministrationDrpDwn;

	@FindBy(xpath = "(//a[text()='Locations'])[2]")
	public WebElement Locations;

	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement addUser;

	@FindBy(xpath = "//mat-label[text()='Property ']/../../..//mat-select//div//div//div")
	public WebElement PM_PropertyDrpDwn;

	@FindBy(xpath = "//input[@placeholder='Location']")
	public WebElement Location;

	@FindBy(xpath = "//input[@placeholder='Description']")
	public WebElement description;

	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement status;

	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement SubmitButton;

	@FindBy(xpath = "//div[@aria-label='Location added successfully']")
	public WebElement locations_Added_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex. Location']")
	public WebElement Search_box;

	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;

	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;

	@FindBy(xpath = "//div[@aria-label='Location updated successfully']")
	public WebElement locations_updated_SuccessMsg;

	@FindBy(xpath = "//span[contains(text(),'Filter')]")
	public WebElement Filter_Btn;

	@FindBy(xpath = "//mat-label[text()='Property ']/../../..//mat-select//div//div//div")
	public WebElement Category_DrpDwn;

	@FindBy(xpath = "//span[text()='Clear Filter']")
	public WebElement Clear_btn;

	WebDriverWait wait = new WebDriverWait(driver, 10);

	public Locations(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void navigate_to_locations_page() throws Exception {
		normalwait(3000);
		elementClick(AdministrationDrpDwn);
		elementClick(Locations);
	}

	public void add_button_in_locations_page() throws Exception {

		normalwait(3000);
		elementClick(addUser);
	}

	public void fill_mandatory_fields_in_locations_page() throws Exception {

		normalwait(2000);
		Select_DrpDwn(PM_PropertyDrpDwn, "COURTYARD EDGEWATER NYC AREA");
		normalwait(3000);
		elementSendKeys(Location, "humpy");
		elementSendKeys(description, "testing");
		normalwait(3000);
		Select_DrpDwn(status, "Active");
	}

	public void click_on_submit_button() throws Exception {

		normalwait(5000);
		elementClick(SubmitButton);
	}

	public void locations_added_successfully_message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(locations_Added_SuccessMsg));
		Assert.assertTrue(locations_Added_SuccessMsg.isDisplayed());
		System.out.println(" locations added successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();
	}

	public void user_search_the_location() throws Exception {

		normalwait(5000);
		elementSendKeys(Search_box, "COURTYARD EDGEWATER NYC AREA");
	}

	public void click_on_edit_option() throws Exception {

		elementClick(select_DrpDwn);
		elementClick(edit_DrpDwn);
	}

	public void edit_the_fields_in_locations_page() throws Exception {

		normalwait(3000);
		elementClear(Location);
		elementSendKeys(Location, "jaipur");

	}

	public void click_submit_button() throws Exception {

		normalwait(5000);
		elementClick(SubmitButton);
	}

	public void locations_updated_successfully_message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(locations_updated_SuccessMsg));
		Assert.assertTrue(locations_updated_SuccessMsg.isDisplayed());
		System.out.println(" locations updated successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();
	}

	public void click_on_filter_button_in_locations_page() throws Exception {

		normalwait(3000);
		elementClick(Filter_Btn);
	}

	public void give_the_required_details_in_locations_page() throws Exception {

		normalwait(3000);
		Select_DrpDwn(Category_DrpDwn, "COURTYARD EDGEWATER NYC AREA");

	}

	public void clear_filter_in_locations_page() throws Exception {

		normalwait(3000);
		actionClickElement(Clear_btn);
		Robot rob = new Robot();
        rob.keyPress(KeyEvent.VK_ESCAPE);
        rob.keyRelease(KeyEvent.VK_ESCAPE); 
	}

}
