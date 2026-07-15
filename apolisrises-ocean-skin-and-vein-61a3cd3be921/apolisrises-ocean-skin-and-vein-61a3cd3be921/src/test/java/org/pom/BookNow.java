package org.pom;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BookNow extends FunctionalLibrary {

//	Automation script for book now, contact us, request an appointment module
	public WebDriver driver;

	public BookNow(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(id = "fscf_name1")
	public WebElement name;

	@FindBy(id = "fscf_email1")
	public WebElement email;

	@FindBy(id = "fscf_field1_8")
	public WebElement phone;

	@FindBy(id = "fscf_field1_2")
	public WebElement subject;

	@FindBy(id = "fscf_field1_3")
	public WebElement message;

	@FindBy(id = "fscf_field1_4")
	public WebElement areaOfInterest;

	@FindBy(id = "fscf_field1_5")
	public WebElement howDidYouHearAboutUs;


	public void requestAnAppointment() throws Exception {

		jsElementClick("//a[text()='Request an Appointment']");

	}

	public void detailsForAnAppointment() throws Exception {

		String fullName = getData("Booking Details", 1, 0);
		elementSendKeys(name, fullName);

		String emailId = getData("Booking Details", 1, 1);
		elementSendKeys(email, emailId);

		String phoneNum = getData("Booking Details", 1, 2);
		elementSendKeys(phone, phoneNum);

		String SubjectText = getData("Booking Details", 1, 3);
		elementSendKeys(subject, SubjectText);

		Thread.sleep(10000);
		String messageText = getData("Booking Details", 1, 4);
		elementSendKeys(message, messageText);

		selectDropDown(areaOfInterest, "index", "0");

		selectDropDown(howDidYouHearAboutUs, "index", "3");

		takeScreenShot();

	}

	public void submitButton() throws Exception {

		jsElementClick("//input[@id='fscf_submit1']");
	
		takeScreenShot();
		
		quitBrowser();
		

	}

}
