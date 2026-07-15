package org.pageobject;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/*
* 
* Parkroll_BE_ReservationSummary.java created on 25-08-2023
* 
* @author ID-0942
* 
*/
public class Parkroll_BE_ReservationSummary extends FunctionalLibrary {

	@FindBy(xpath = "//a[text()='Reservation summary ']")
	public WebElement reservationSummary;
	
	@FindBy(xpath = "//select[@class='form-control ng-untouched ng-pristine ng-valid']")
	public WebElement property_Drpdwn;
	
	@FindBy(xpath = "//h4[text()='Dashboard']")
	public WebElement Dashboard;
	
	@FindBy(xpath = "//div[text()=' Reservations made ']")
	public WebElement  Reservationsmade ;
	
	public WebDriver driver;
	
	public Parkroll_BE_ReservationSummary(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	public void reservation_summary_page() throws Exception {
		
		normalwait(15000);
		waitUntilElementVisibility(Dashboard);
		
		normalwait(3000);
		jsClick(reservationSummary);
		
	}
	
	public void select_the_property() throws Exception {
		
		normalwait(10000);
		waitUntilElementVisibility(Reservationsmade);
		
		normalwait(3000);
		drpdwn(property_Drpdwn, "8");	

	}
	
	public void filter_datas_and_view() throws Exception {

		normalwait(3000);
		findbyXpath("(//input[@class='form-control ng-untouched ng-pristine ng-valid'])[1]").click();
		normalwait(6000);
		driver.findElement(By.xpath("(//table[@class='days weeks']//tbody/tr/td/span[text()='1'])[1]")).click();

		normalwait(3000);
		driver.findElements(By.xpath("//table[@class='days weeks']//td"));
		normalwait(3000);
		driver.findElement(By.xpath("(//span[text()='25'])[1]")).click();

	}
	

}
