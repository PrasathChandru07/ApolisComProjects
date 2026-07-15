package org.pageobject;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/*
* 
* Parkroll_BE_PropertyDetails.java created on 28-08-2023
* 
* @author ID-0942
* 
*/

public class Parkroll_BE_PropertyDetails extends FunctionalLibrary {
	
	@FindBy(xpath = "//a[text()='Property Details ']")
	public WebElement Propertydetails;
	
	@FindBy(xpath = "//div[@class='facility-details']//div/h5[text()='AC HOTEL BY MARRIOTT LOS ANGELES SOUTH BAY ']")
	public WebElement PropertyName;

	@FindBy(xpath = "//a[text()=' Location Details ']")
	public WebElement locationdetails;
	
	@FindBy(xpath = "//a[text()=' Additional Admins ']")
	public WebElement additionalAdmin;
	
	public WebDriver driver;

	public Parkroll_BE_PropertyDetails(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void property_details_page() throws Exception {

		normalwait(5000);
		jsClick(Propertydetails);
		
	}
	
	public void click_a_property() throws Exception {
		
		normalwait(5000);
		jsClick(PropertyName);

	}
	
	public void location_details() throws Exception {
		
		normalwait(5000);
		jsClick(locationdetails);

	}
	
	public void additional_admins() throws Exception {

		normalwait(5000);
		jsClick(additionalAdmin);
	}

}
