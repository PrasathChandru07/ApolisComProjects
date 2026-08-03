package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AnnualCalendarPage {

	WebDriver driver;

	public AnnualCalendarPage(WebDriver driver) {
		this.driver = driver;
	}

	// Annual Calendar Menu
	private By annualCalendarMenu = By.linkText("Annual Calendar");

	// Page Heading
	private By pageHeading = By.xpath("//h2[contains(text(),'Annual Calendar')]");

	// Calendar image/PDF (update if needed)\
	private By calendarImage = By.xpath("//img[contains(@src,'calendar')]");

	// Click Annual Calendar menu
	 
	public void clickAnnualCalendar() {
		driver.findElement(annualCalendarMenu).click();
	}

	  //Verify Annual Calendar page is displayed
	  
	public boolean isAnnualCalendarPageDisplayed() {
		return driver.findElement(pageHeading).isDisplayed();
	}

	//Verify Calendar image is displayed
	
	public boolean isCalendarDisplayed() {
		return driver.findElement(calendarImage).isDisplayed();
	}

	// Get page title
	 
	public String getPageTitle() {
		return driver.getTitle();
	}

}
