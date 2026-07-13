package org.pageobject;

/*
* 
* Parkroll_BE_Reports.java created on 27-09-2023
* 
* @author ID-0942
* 
*/

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Parkroll_BE_Reports extends FunctionalLibrary{
	
	@FindBy(xpath = "(//a[text()=' Reports '])[1]")
	public WebElement reports;
	
	@FindBy(xpath = "//span[@class='dropdown-btn']")
	public WebElement Property_DrpDwn;
	
	@FindBy(xpath = "//div[text()='Select All']")
	public WebElement select_All_Btn;
	
	@FindBy(xpath = "//select[@class='form-control ng-untouched ng-pristine ng-valid']")
	public WebElement filter_DrpDwn;
	
	public WebDriver driver;

	public Parkroll_BE_Reports(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void landing_on_the_reports_page() throws Exception {

		normalwait(3000);
		jsClick(reports);
		
	}
	
	public void select_all_properties() throws Exception {

		normalwait(3000);
		jsClick(Property_DrpDwn);
		
		jsClick(select_All_Btn);
		
		normalwait(3000);
		jsClick(Property_DrpDwn);
		
	}
	
	public void validate_the_reports() {
		
		drpdwn(filter_DrpDwn, "last_30_days");
		
		
		normalwait(3000);
		Select select1 = new Select(driver.findElement(By.xpath("//select[@class='form-control ng-valid ng-dirty ng-touched']")));
		String option1 = "this_fiscal_quarter";
		select1.selectByValue(option1);
		
		normalwait(3000);
		Select select2 = new Select(driver.findElement(By.xpath("//select[@class='form-control ng-valid ng-dirty ng-touched']")));
		String option2 = "this_fiscal_year";
		select2.selectByValue(option2);
		
		normalwait(3000);
		Select select3 = new Select(driver.findElement(By.xpath("//select[@class='form-control ng-valid ng-dirty ng-touched']")));
		String option3 = "last_month";
		select3.selectByValue(option3);
		
		normalwait(3000);
		Select select4 = new Select(driver.findElement(By.xpath("//select[@class='form-control ng-valid ng-dirty ng-touched']")));
		String option4 = "last_fiscal_quarter";
		select4.selectByValue(option4);
		
		normalwait(3000);
		Select select5 = new Select(driver.findElement(By.xpath("//select[@class='form-control ng-valid ng-dirty ng-touched']")));
		String option5 = "last_fiscal_year";
		select5.selectByValue(option5);

	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
