package org.pageobject;

import java.util.Iterator;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/*
* 
* Parkroll_BE_Stadium.java created on 12-09-2023
* 
* @author ID-0942
* 
*/

public class Parkroll_BE_Stadium extends FunctionalLibrary{

	@FindBy(xpath = "(//a[text()='Stadium'])[1]")
	public WebElement stadiumBtn;
	
	@FindBy(xpath = "(//a[text()='Stadium Group '])[1]")
	public WebElement stadiumGroupBtn;
	
	@FindBy(xpath = "(//a[text()='Add'])[1]")
	public WebElement AddBtn;
	
	@FindBy(xpath = "//button[text()='Submit']")
	public WebElement SubmitBtn;
	
	@FindBy(xpath = "//input[@placeholder='Stadium Group Name']")
	public WebElement StadiumGroupName;
	
	@FindBy(xpath = "//select[@formcontrolname='status']")
	public WebElement Status;
	
	@FindBy(xpath = "//input[@aria-controls='parkingtable']")
	public WebElement Search;
	
	@FindBy(xpath = "//table//tbody//tr//td[3]//button")
	public WebElement selectBtn;
	
	@FindBy(xpath = "//table//tbody//tr//td[3]//ul//i")
	public WebElement editBtn;
	
	@FindBy(xpath = "//div[@aria-label='Stadium group saved successfully!']")
	public WebElement successpopup;
	
	@FindBy(xpath = "(//a[text()='Stadium Event '])[1]")
	public WebElement stadiumeventBtn;
	
	@FindBy(xpath = "//select[@formcontrolname='group_id']")
	public WebElement stadiumGroupNameDrpdwn;
	
	@FindBy(xpath = "//input[@formcontrolname='address']")
	public WebElement LocationTxtBox;
	
	@FindBy(xpath = "//input[@formcontrolname='stadium_name']")
	public WebElement StadiumNameTxtBox;
	
	@FindBy(xpath = "//input[@formcontrolname='team_name']")
	public WebElement TeamNameTxtBox;
	
	@FindBy(xpath = "//textarea[@formcontrolname='event_name']")
	public WebElement EventTxtBox;
	
	@FindBy(xpath = "//input[@formcontrolname='from_date']")
	public WebElement EventDate;
	
	@FindBy(xpath = "//select[@formcontrolname='from_hour']")
	public WebElement EventTime;
	
	@FindBy(xpath = "//input[@formcontrolname='to_date']")
	public WebElement EventToDate;
	
	@FindBy(xpath = "//select[@formcontrolname='to_hour']")
	public WebElement EventToTime;
	
	@FindBy(xpath = "(//select[@formcontrolname='status'])[2]")
	public WebElement EventStatus;
	
	@FindBy(xpath = "//div[@aria-label='Stadium details saved successfully!']")
	public WebElement popupVerify;
	
	@FindBy(xpath = "//table//tbody//tr//td//button")
	public WebElement EventselectBtn;
	
	@FindBy(xpath = "//table//tbody//tr//td//ul//i")
	public WebElement EventeditBtn;
	
	@FindBy(xpath = "//button[text()='Add Event']")
	public WebElement AddEventBtn;
	
	@FindBy(xpath = "(//textarea[@formcontrolname='event_name'])[2]")
	public WebElement EventTxtBox1;
	
	@FindBy(xpath = "(//input[@formcontrolname='from_date'])[2]")
	public WebElement EventDate1;
	
	@FindBy(xpath = "(//select[@formcontrolname='from_hour'])[2]")
	public WebElement EventTime1;
	
	@FindBy(xpath = "(//input[@formcontrolname='to_date'])[2]")
	public WebElement EventToDate1;
	
	@FindBy(xpath = "(//select[@formcontrolname='to_hour'])[2]")
	public WebElement EventToTime1;
	
	@FindBy(xpath = "(//select[@formcontrolname='status'])[3]")
	public WebElement EventStatus1;
	
	public WebDriver driver;

	public Parkroll_BE_Stadium(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	public void stadium_group_page() throws Exception {

		normalwait(3000);
		jsClick(stadiumBtn);
		jsClick(stadiumGroupBtn);
		
	}
	
	public void click_add() throws Exception {

		normalwait(3000);
		jsClick(AddBtn);
		
	}
	
	public void enter_all_details_and_click_submit() throws Exception {

		try {
			
			normalwait(3000);
			elementSendKeys(StadiumGroupName, "Nehru Stadium");
			drpdwn(Status, "0");
			
		} catch (Exception e) {

			System.out.println("Unable to work sendkeys or dropdown");
			
		}
		
		normalwait(3000);
		jsClick(SubmitBtn);
		
	}
	
	public void search_stadium_and_edit() throws Exception {

		elementSendKeys(Search, "Nehru Stadium");
		
		normalwait(3000);
		jsClick(selectBtn);
		jsClick(editBtn);
		drpdwn(Status, "1");
		normalwait(3000);
		jsClick(SubmitBtn);
		
		popupVerify(successpopup);

	}
	
	public void click_stadium_event() throws Exception {

		normalwait(3000);
		jsClick(stadiumBtn);
		jsClick(stadiumeventBtn);
	
	}
	
	public void adds_an_event() throws Exception {

		normalwait(3000);
		jsClick(AddBtn);
		try {
			
			drpdwn(stadiumGroupNameDrpdwn, "12");
			
		} catch (Exception e) {

			System.out.println("Unable to select by dropdown");
			
		}
		
		try {
			
			elementSendKeys(LocationTxtBox, "3915 Armbrester Drive, Los Angeles, CA");
			elementSendKeys(StadiumNameTxtBox, "Nehru Stadium");
			elementSendKeys(TeamNameTxtBox, "MI vs CSK");
			
		} catch (Exception e) {

			System.out.println("Unable to send text by sendkeys");
			
		}
		
		drpdwn(Status, "1");
		
		try {
			
			elementSendKeys(EventTxtBox, "IPL");
			
		} catch (Exception e) {

			System.out.println("Unable to send text by sendkeys");
			
		}
		
		try {
			
			elementSendKeys(EventDate, "25-Sep-2023");
			drpdwn(EventTime, "07:00 PM");
			
		} catch (Exception e) {

			System.out.println("Unable to select date");
			
		}
		
		try {
			
			elementSendKeys(EventToDate, "25-Sep-2023");
			drpdwn(EventToTime, "11:00 PM");
			drpdwn(EventStatus, "1");
			
		} catch (Exception e) {

			System.out.println("Unable to select date");
			
		}
		
		normalwait(3000);
		jsClick(SubmitBtn);
		
		
	}
	
	public void get_sadium_details_saved_successfully_popup() throws Exception {

		popupVerify(popupVerify);
		
		screenShot();
		
	}
	
	public void search_stadium_event_and_edit() throws Exception {

		elementSendKeys(Search, "Nehru Stadium");
		normalwait(3000);
		jsClick(EventselectBtn);
		jsClick(EventeditBtn);
		
	}
	
	public void add_additional_event() throws Exception {

		normalwait(3000);
		jsClick(AddEventBtn);
		
		
		try {
			
			elementSendKeys(EventTxtBox1, "IPL");
			
		} catch (Exception e) {

			System.out.println("Unable to send text by sendkeys");
			
		}
		
		try {
			
			elementSendKeys(EventDate1, "26-Sep-2023");
			drpdwn(EventTime1, "07:00 PM");
			
		} catch (Exception e) {

			System.out.println("Unable to select date");
			
		}
		
		try {
			
			elementSendKeys(EventToDate1, "26-Sep-2023");
			drpdwn(EventToTime1, "11:00 PM");
			drpdwn(EventStatus1, "1");
			
		} catch (Exception e) {

			System.out.println("Unable to select date");
			
		}
		
		normalwait(3000);
		jsClick(SubmitBtn);
		
	}
	
	public void get_sadium_details_saved_successfully_popup_of_additional_event() throws Exception {
		
		popupVerify(popupVerify);
		
		screenShot();
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
