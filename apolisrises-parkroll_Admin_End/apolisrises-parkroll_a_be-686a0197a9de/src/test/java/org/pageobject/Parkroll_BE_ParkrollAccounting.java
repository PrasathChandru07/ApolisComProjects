package org.pageobject;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/*
* 
* Parkroll_BE_ParkrollAccounting.java created on 26-09-2023
* 
* @author ID-0942
* 
*/
public class Parkroll_BE_ParkrollAccounting extends FunctionalLibrary{

	@FindBy(xpath = "(//a[text()='Parkroll Accounting '])[1]")
	public WebElement ParkrollAccounting;
	
	@FindBy(xpath = "//input[@placeholder='From Date']")
	public WebElement FromDate;
	
	@FindBy(xpath = "//input[@placeholder='To Date']")
	public WebElement ToDate;
	
	@FindBy(xpath = "//input[@aria-controls='parkingtable']")
	public WebElement searchTxtbox;
	
	@FindBy(xpath = "//table//tr//td[2]//a")
	public WebElement ReservationBookedBtn;
	
	@FindBy(xpath = "//table//tr//td[3]//a")
	public WebElement ReservationCancelledBtn;
	
	public WebDriver driver;

	public Parkroll_BE_ParkrollAccounting(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	public void landing_on_the_parkroll_accounting() throws Exception {

		normalwait(3000);
		jsClick(ParkrollAccounting);
		
	}
	
	public void filter_property_list_by_from_and_to_date() throws Exception {

		try {
			
			elementClear(FromDate);
			normalwait(3000);
			elementSendKeys(FromDate, "01-Sep-2023");
			
			normalwait(3000);
			elementClear(ToDate);
			elementSendKeys(ToDate, "01-Oct-2023");
			normalwait(5000);
			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			
		} catch (Exception e) {

			System.out.println("Unable to select date");
			
		}
		
		normalwait(5000);
		elementSendKeys(searchTxtbox, "AC HOTEL BY MARRIOTT LOS ANGELES SOUTH BAY");

	}
	
	public void reservation_booked_button() throws Exception {

		normalwait(3000);
		jsClick(ReservationBookedBtn);
		
		normalwait(8000);
		navigateBack();

	}
	
	public void reservation_cancelled_button() throws Exception {

		normalwait(3000);
		jsClick(ReservationCancelledBtn);
		
	}
}
