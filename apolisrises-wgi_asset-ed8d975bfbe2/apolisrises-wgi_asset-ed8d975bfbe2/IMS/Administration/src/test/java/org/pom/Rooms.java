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

public class Rooms extends BaseClass {

	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='Administration']")
	public WebElement AdministrationDrpDwn;

	@FindBy(xpath = "(//a[text()='Rooms'])[2]")
	public WebElement Rooms;

	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement add;

	@FindBy(xpath = "//mat-label[text()='Property ']/../../..//mat-select//div//div//div")
	public WebElement Property_DrpDwn;

	@FindBy(xpath = "//input[@placeholder='Room Number']")
	public WebElement room_no;

	@FindBy(xpath = "//input[@formcontrolname='description']")
	public WebElement Description;

	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement status;

	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement SubmitButton;

	@FindBy(xpath = "//div[@aria-label='Room No added successfully']")
	public WebElement rooms_Added_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex. Room No']")
	public WebElement Search_box;

	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;

	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;

	@FindBy(xpath = "//div[@aria-label='Room No updated successfully']")
	public WebElement rooms_updated_SuccessMsg;

	@FindBy(xpath = "//span[contains(text(),'Filter')]")
	public WebElement Filter_Btn;

	@FindBy(xpath = "//span[text()='Clear Filter']")
	public WebElement Clear_btn;

	WebDriverWait wait = new WebDriverWait(driver, 10);

	public Rooms(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void navigate_to_rooms_page() throws Exception {
		normalwait(3000);
		elementClick(AdministrationDrpDwn);
		elementClick(Rooms);

	}

	public void click_on_add_button() throws Exception {

		normalwait(5000);
		elementClick(add);
	}

	public void give_the_mandatory_fields_in_rooms_page() throws Exception {

		normalwait(3000);
		Select_DrpDwn(Property_DrpDwn, "COURTYARD EDGEWATER NYC AREA");
		elementSendKeys(room_no, "157");
		elementSendKeys(Description, "security");
		normalwait(3000);
		Select_DrpDwn(status, "Active");

	}

	public void click_on_submit_button() throws Exception {

		normalwait(5000);
		elementClick(SubmitButton);
	}

	public void rooms_added_successfully_message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(rooms_Added_SuccessMsg));
		Assert.assertTrue(rooms_Added_SuccessMsg.isDisplayed());
		System.out.println(" service_map Added successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();
	}

	public void search_the_rooms() throws Exception {


		normalwait(5000);
		elementSendKeys(Search_box, "COURTYARD EDGEWATER NYC AREA");
	}

	public void edit_option_in_rooms_page() throws Exception {

		elementClick(select_DrpDwn);
		elementClick(edit_DrpDwn);

	}

	public void edit_the_fields_in_rooms_page() throws Exception {


		normalwait(3000);
		Select_DrpDwn(status, "Inactive");
	}

	public void submit_button_in_rooms_page() throws Exception {

		normalwait(3000);
		elementClick(SubmitButton);

	}

	public void rooms_updated_successfully_message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(rooms_updated_SuccessMsg));
		Assert.assertTrue(rooms_updated_SuccessMsg.isDisplayed());
		System.out.println(" service_map Updated successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();
	}

	public void filter_button_in_rooms_page() throws Exception {

		normalwait(3000);
		elementClick(Filter_Btn);

	}

	public void give_the_required_details() throws Exception {

		normalwait(3000);
		Select_DrpDwn(Property_DrpDwn, "COURTYARD EDGEWATER NYC AREA");

	}

	public void clear_filter_in_rooms_page() throws Exception {

		normalwait(3000);
		actionClickElement(Clear_btn);
		Robot rob = new Robot();
        rob.keyPress(KeyEvent.VK_ESCAPE);
        rob.keyRelease(KeyEvent.VK_ESCAPE); 
	}

}
