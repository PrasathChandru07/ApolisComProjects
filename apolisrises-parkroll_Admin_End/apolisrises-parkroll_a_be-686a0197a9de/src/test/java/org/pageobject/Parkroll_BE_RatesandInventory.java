package org.pageobject;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/*
* 
* Parkroll_BE_RatesandInventory.java created on 28-08-2023
* 
* @author ID-0942
* 
*/
public class Parkroll_BE_RatesandInventory extends FunctionalLibrary{

	@FindBy(xpath = "(//a[text()='Rates & Inventory '])[1]")
	public WebElement ratesandinventory;
	
	@FindBy(xpath = "(//select[@class='form-control ng-untouched ng-pristine ng-valid'])[1]")
	public WebElement property_Drpdwn;
	
	@FindBy(xpath = "//*[@id=\"1\"]/app-base-inventory/div/div/form/div/div/div[1]/div/div[1]/input")
	public WebElement CoveredSelfParkingRate;
	
	@FindBy(xpath = "//*[@id=\"1\"]/app-base-inventory/div/div/form/div/div/div[1]/div/div[2]/input")
	public WebElement CoveredSelfParkingSpot;
	
	@FindBy(xpath = "//*[@id=\"1\"]/app-base-inventory/div/div/form/div/div/div[3]/div/div/input")
	public WebElement MonthlyRate;
	
	@FindBy(xpath = "//*[@id=\"1\"]/app-base-inventory/div/div/form/div/div/div[5]/div/div/input")
	public WebElement TwoDaysParkingRate;
	
	@FindBy(xpath = "//*[@id=\"1\"]/app-base-inventory/div/div/form/div/div/div[2]/div/div[1]/input")
	public WebElement CoveredValetParkingRate;
	
	@FindBy(xpath = "//*[@id=\"1\"]/app-base-inventory/div/div/form/div/div/div[2]/div/div[2]/input")
	public WebElement CoveredValetParkingSpot;
	
	@FindBy(xpath = "//*[@id=\"1\"]/app-base-inventory/div/div/form/div/div/div[4]/div/div/input")
	public WebElement OneDayParkingRate;
	
	@FindBy(xpath = "//*[@id=\"1\"]/app-base-inventory/div/div/form/div/div/div[6]/div/div/input")
	public WebElement ThreeDayParkingRate;
	
	@FindBy(xpath = "//button[text()='Change Default Rate']")
	public WebElement ChangeDefaultRateBtn;
	
	@FindBy(xpath = "//button[text()='Change to Default ']")
	public WebElement ChangeToDefaultBtn;
	
	@FindBy(xpath = "//button[text()=' Add inventory Exceptions ']")
	public WebElement  AddinventoryExceptionsBtn;
	
	@FindBy(xpath = "//input[@placeholder='Title']")
	public WebElement  titleTxtBox;
	
	@FindBy(xpath = "//textarea[@placeholder='Description']")
	public WebElement DescriptionTxtBox;
	
	@FindBy(xpath = "//input[@placeholder='Amount']")
	public WebElement AmountTxtBox;
	
	@FindBy(xpath = "//input[@placeholder='Spots']")
	public WebElement SpotsTxtBox;
	
	@FindBy(xpath = "//span[@class='dropdown-btn']//span[text()='Select Days']")
	public WebElement SelectDays;
	
	@FindBy(xpath = "(//span[@class='dropdown-btn'])[2]")
	public WebElement closedays;
	
	@FindBy(xpath = "//div[text()='Select All']")
	public WebElement SelectAllDays;
	
	@FindBy(xpath = "//select[@placeholder='Option']")
	public WebElement OptionDrpdwn;
	
	@FindBy(xpath = "//select[@placeholder='Type']")
	public WebElement TypeDrpdwn;
	
	@FindBy(xpath = "//select[@placeholder='From']")
	public WebElement TimerangeDrpdwn;
	
	@FindBy(xpath = "//input[@formcontrolname='dateRange']")
	public WebElement dateRange;
	
	@FindBy(xpath = "//button[text()='Save']")
	public WebElement saveBtn;
	
	@FindBy(xpath = "//a[text()=' Rates and Blackouts ']")
	public WebElement RatesandBlackoutsBtn;
	
	@FindBy(xpath = "(//input[@placeholder='Search'])[2]")
	public WebElement searchTxtbox;
	
	@FindBy(xpath = "(//button[text()='Edit Price'])[1]")
	public WebElement editBtn;
	
	@FindBy(xpath = "(//input[@class='ng-untouched ng-pristine ng-valid ng-star-inserted'])[1]")
	public WebElement priceTxtbox;
	
	@FindBy(xpath = "(//button[text()='Save Price'])[1]")
	public WebElement savePriceBtn;
	
	@FindBy(xpath = "//select[@class='form-control ng-untouched ng-pristine ng-valid']")
	public WebElement ParkingOptionDrpdwn;
	
	@FindBy(xpath = "//span[@class='dropdown-btn']")
	public WebElement filterdayDrpdwn;
	
	@FindBy(xpath = "//div[text()='UnSelect All']")
	public WebElement UnSelectAlldayDrpdwn;
	
	@FindBy(xpath = "//div[text()='Select All']")
	public WebElement SelectAlldayDrpdwn;
	
	@FindBy(xpath = "//table[@class='table table-light table-bordered']/tbody/tr[1]/td[2]//input")
	public WebElement Ratetxtbox;
	
	@FindBy(xpath = "//table[@class='table table-light table-bordered']/tbody/tr[1]/td[3]//label")
	public WebElement Rasoldoutcheckbox;
	
	@FindBy(xpath = "//table[@class='table table-light table-bordered']/tbody/tr[1]/td[4]/input")
	public WebElement spottxtbox1;
	
	@FindBy(xpath = "//button[text()='Update Rates and Sold Out Dates']")
	public WebElement updateBtn;
	
	public WebDriver driver;

	public Parkroll_BE_RatesandInventory(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	public void rates_and_inventory_page() throws Exception {

		normalwait(3000);
		jsClick(ratesandinventory);
		
	}
	
	public void select_madison_st_building_property() {
		
		normalwait(3000);
		drpdwn(property_Drpdwn, "118");

	}
	
	public void validate_base_inventory_and_rates() throws Exception {

		normalwait(3000);
		elementClear(CoveredSelfParkingRate);
		elementSendKeys(CoveredSelfParkingRate, "30");
		
		normalwait(3000);
		elementClear(CoveredSelfParkingSpot);
		elementSendKeys(CoveredSelfParkingSpot, "25");
		
		normalwait(3000);
		elementClear(MonthlyRate);
		elementSendKeys(MonthlyRate, "350");
		
		normalwait(3000);
		elementClear(TwoDaysParkingRate);
		elementSendKeys(TwoDaysParkingRate, "100");
		
		normalwait(3000);
		elementClear(CoveredValetParkingRate);
		elementSendKeys(CoveredValetParkingRate, "60");
		
		normalwait(3000);
		elementClear(CoveredValetParkingSpot);
		elementSendKeys(CoveredValetParkingSpot, "25");
		
		normalwait(3000);
		elementClear(OneDayParkingRate);
		elementSendKeys(OneDayParkingRate, "80");
		
		normalwait(3000);
		elementClear(ThreeDayParkingRate);
		elementSendKeys(ThreeDayParkingRate, "100");
		
		normalwait(3000);
		jsClick(ChangeDefaultRateBtn);
	}
	
	public void change_daily_inventory() throws Exception {
		
		normalwait(3000);
		findbyXpath("(//input[@class='form-control ng-untouched ng-pristine ng-valid'])[1]").click();
		normalwait(6000);
		driver.findElement(By.xpath("(//table[@class='days weeks']//tbody/tr/td/span[text()='1'])[3]")).click();

		normalwait(3000);
		driver.findElements(By.xpath("//table[@class='days weeks']//td"));
		normalwait(3000);
		driver.findElement(By.xpath("(//span[text()='25'])[1]")).click();

		normalwait(3000);
		jsClick(ChangeToDefaultBtn);
		
	}
	
	public void daily_inventory_exceptions() throws Exception {
		
		normalwait(3000);
		jsClick(AddinventoryExceptionsBtn);
		
		elementSendKeys(titleTxtBox, "Weekly offer");
		
		elementSendKeys(DescriptionTxtBox, "Weekly offer");
		
		elementSendKeys(AmountTxtBox, "10");
		
		elementSendKeys(SpotsTxtBox, "10");
		
		normalwait(3000);
		jsClick(SelectDays);
		
		normalwait(3000);
		jsClick(SelectAllDays);
		normalwait(3000);
		jsClick(closedays);
		
		normalwait(3000);
		drpdwn(OptionDrpdwn	, "2");
		
		normalwait(3000);
		drpdwn(TypeDrpdwn, "1");
		
		normalwait(3000);
		drpdwn(TimerangeDrpdwn, "10");
		
		normalwait(3000);
		findbyXpath("//input[@formcontrolname='dateRange']").click();
		normalwait(6000);
		driver.findElement(By.xpath("(//table[@class='days weeks']//tbody/tr/td/span[text()='1'])[3]")).click();

		normalwait(3000);
		driver.findElements(By.xpath("//table[@class='days weeks']//td"));
		normalwait(3000);
		driver.findElement(By.xpath("(//span[text()='25'])[1]")).click();
		
		normalwait(3000);
		jsClick(saveBtn);
		
		

	}
	
	public void rates_and_blackouts() throws Exception {

		jsClick( RatesandBlackoutsBtn );
		
	}
	
	public void filter_by_date() {
		
		try {
			
			normalwait(3000);
			findbyXpath("(//input[@class='form-control ng-untouched ng-pristine ng-valid'])").click();
			normalwait(6000);
			driver.findElement(By.xpath("(//table[@class='days weeks']//tbody/tr/td/span[text()='1'])[3]")).click();

			normalwait(3000);
			driver.findElements(By.xpath("//table[@class='days weeks']//td"));
			normalwait(3000);
			driver.findElement(By.xpath("(//span[text()='25'])[1]")).click();
			
		} catch (Exception e) {

			System.out.println("Unable to filter date");
			
		}

		
	}
	
	public void validate_exception() throws Exception {

		normalwait(3000);
		elementSendKeys(searchTxtbox, "10");
		
		normalwait(3000);
		jsClick(editBtn);
		
		elementClear(priceTxtbox);
		
		normalwait(3000);
		elementSendKeys(priceTxtbox, "12");
		
		normalwait(3000);
		jsClick(savePriceBtn);
		
	}
	
	public void daily_rates() throws Exception {
		
		normalwait(3000);
		drpdwn(ParkingOptionDrpdwn, "1");
		
		normalwait(3000);
		jsClick(filterdayDrpdwn);
		
		normalwait(3000);
		jsClick(UnSelectAlldayDrpdwn);
		
		normalwait(3000);
		jsClick(SelectAlldayDrpdwn);
		
		normalwait(3000);
		jsClick(filterdayDrpdwn);
		
		elementClear(Ratetxtbox);
		
		normalwait(3000);
		elementSendKeys(Ratetxtbox, "25");
		
		normalwait(3000);
		jsClick(Rasoldoutcheckbox);
		
		elementClear(spottxtbox1);
		normalwait(3000);
		elementSendKeys(spottxtbox1, "25");
		
	}
	
	public void update_rates_and_sold_out_date() throws Exception {

		normalwait(3000);
		jsClick(updateBtn);
		
	}
	
}
