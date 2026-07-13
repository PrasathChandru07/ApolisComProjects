package org.pageobject;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/*
* 
* Parkroll_BE_Accounting.java created on 07-09-2023
* 
* @author ID-0942
* 
*/
public class Parkroll_BE_Accounting extends FunctionalLibrary{

	@FindBy(xpath = "(//a[text()='Accounting '])[1]")
	public WebElement accounting;
	
	@FindBy(xpath = "(//select[@class='form-control ng-untouched ng-pristine ng-valid'])[1]")
	public WebElement property_Drpdwn;
	
	@FindBy(xpath = "//tbody/tr[1]/td[2]/a")
	public WebElement reservationsBooked;
	
	@FindBy(xpath = "//h4[text()='Valid Reservations']")
	public WebElement validreservationsPage;
	
	@FindBy(xpath = "//tbody/tr[1]/td[3]/a")
	public WebElement reservationscancelled;
	
	public WebDriver driver;

	public Parkroll_BE_Accounting(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	public void accounting_page() throws Exception {

		normalwait(3000);
		jsClick(accounting);
		
	}
	
	public void select_property_and_filter_by_date() {

		normalwait(3000);
		drpdwn(property_Drpdwn, "8");
		
		try {
			
			normalwait(3000);
			findbyXpath("(//input[@class='form-control ng-untouched ng-pristine ng-valid'])[1]").click();
			normalwait(6000);
			driver.findElement(By.xpath("(//table[@class='days weeks']//tbody/tr/td/span[text()='1'])[3]")).click();
		
			normalwait(3000);
			driver.findElements(By.xpath("//table[@class='days weeks']//td"));
			normalwait(3000);
			driver.findElement(By.xpath("(//span[text()='25'])[1]")).click();
		
			
		} catch (Exception e) {
			
			System.out.println("Unable to select by dropdown");
			
		}
		
	}
	
	public void validate_property_list() throws Exception {
		
		normalwait(3000);
		screenShot();
		
	}
	
	public void validate_reservation_booked_list() throws Exception {

		normalwait(3000);
		jsClick(reservationsBooked);
		
		String actualMsg = getElementText(validreservationsPage);
		
		assertEqual(actualMsg, "Valid Reservations", "Actual and expected has been verified");
		
		normalwait(5000);
		navigateBack();
		
	}
	
	public void validate_reservation_cancelled_list() throws Exception {

		normalwait(3000);
		drpdwn(property_Drpdwn, "8");
		
		try {
			
			normalwait(3000);
			findbyXpath("(//input[@class='form-control ng-untouched ng-pristine ng-valid'])[1]").click();
			normalwait(6000);
			driver.findElement(By.xpath("(//table[@class='days weeks']//tbody/tr/td/span[text()='1'])[3]")).click();
		
			normalwait(3000);
			driver.findElements(By.xpath("//table[@class='days weeks']//td"));
			normalwait(3000);
			driver.findElement(By.xpath("(//span[text()='25'])[1]")).click();
		
			
		} catch (Exception e) {
			
			System.out.println("Unable to select by dropdown");
			
		}
		
		normalwait(3000);
		jsClick(reservationscancelled);
		
		String actualMsg = getElementText(validreservationsPage);
		
		assertEqual(actualMsg, "Valid Reservations", "Actual and expected has been verified");
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
