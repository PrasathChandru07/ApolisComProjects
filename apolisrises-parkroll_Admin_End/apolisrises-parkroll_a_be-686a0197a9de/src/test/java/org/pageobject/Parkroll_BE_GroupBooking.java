package org.pageobject;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/*
* 
* Parkroll_BE_GroupBooking.java created on 31-08-2023
* 
* @author ID-0942
* 
*/
public class Parkroll_BE_GroupBooking extends FunctionalLibrary {

	@FindBy(xpath = "(//a[text()=' Group Booking '])[1]")
	public WebElement groupBooking;

	@FindBy(xpath = "(//a[text()='Reservations '])[2]")
	public WebElement ReservationsBtn;

	@FindBy(xpath = "(//a[text()='Rates & Inventory '])[2]")
	public WebElement rateandinventory;

	@FindBy(xpath = "(//select[@class='form-control ng-untouched ng-pristine ng-valid'])[1]")
	public WebElement property_Drpdwn;

	@FindBy(xpath = "//div[@class='form-row padcls']//div//input[@formcontrolname='amount']")
	public WebElement CoveredSelfParkingRate;

	@FindBy(xpath = "//div[@class='form-row padcls']//div//input[@formcontrolname='spots']")
	public WebElement CoveredSelfParkingSpot;

	@FindBy(xpath = "//button[text()='Change Default Rate']")
	public WebElement ChangeDefaultRateBtn;

	@FindBy(xpath = "//button[text()='Change All Rate to Default ']")
	public WebElement ChangeallratestoDefaultBtn;

	@FindBy(xpath = "(//select[@class='form-control ng-untouched ng-pristine ng-valid'])[1]")
	public WebElement OptionDrpdwn;

	@FindBy(xpath = "//table[@class='table table-light table-bordered']/tbody/tr[1]/td[2]//input")
	public WebElement Ratetxtbox;

	@FindBy(xpath = "//table[@class='table table-light table-bordered']/tbody/tr[1]/td[3]//label")
	public WebElement Rasoldoutcheckbox;

	@FindBy(xpath = "//table[@class='table table-light table-bordered']/tbody/tr[1]/td[4]/input")
	public WebElement spottxtbox1;

	@FindBy(xpath = "//button[text()='Update Rates and Sold Out Dates']")
	public WebElement updateBtn;

	@FindBy(xpath = "//tbody/tr[1]/td[1]/a/strong")
	public WebElement reservationid;

	@FindBy(xpath = "//input[@aria-controls='parkingtable']")
	public WebElement searchtxtbox;

	@FindBy(xpath = "//button[@aria-controls='dropdown-config']")
	public WebElement filterBtn;

	@FindBy(xpath = "(//button[@class='btn btn-sm btn-clear'])[1]")
	public WebElement clearFilterBtn;

	public WebDriver driver;

	public Parkroll_BE_GroupBooking(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void group_booking_page() throws Exception {

		normalwait(3000);
		jsClick(groupBooking);

	}

	public void rates_and_inventory() throws Exception {

		normalwait(3000);
		jsClick(rateandinventory);

	}

	public void madison_st_building_property() {

		normalwait(3000);
		drpdwn(property_Drpdwn, "118");

	}

	public void edit_default_rate_parking_spots() throws Exception {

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

			System.out.println("unable to enter dates");

		}

		try {

			normalwait(3000);
			elementClear(CoveredSelfParkingRate);
			elementSendKeys(CoveredSelfParkingRate, "350");

			normalwait(3000);
			elementClear(CoveredSelfParkingSpot);
			elementSendKeys(CoveredSelfParkingSpot, "25");

		} catch (Exception e) {

			System.out.println("unable to enter data");

		}

		normalwait(3000);
		jsClick(ChangeDefaultRateBtn);

	}

	public void change_all_rates_to_default() throws Exception {

		normalwait(3000);
		jsClick(ChangeallratestoDefaultBtn);

	}

	public void change_daily_rates() throws Exception {

		try {

			normalwait(3000);
			drpdwn(OptionDrpdwn, "1");

		} catch (Exception e) {

			System.out.println("Unable to select by dropdown");
		}

		elementClear(Ratetxtbox);

		normalwait(3000);
		elementSendKeys(Ratetxtbox, "500");

		normalwait(3000);
		jsClick(Rasoldoutcheckbox);

		elementClear(spottxtbox1);
		normalwait(3000);
		elementSendKeys(spottxtbox1, "50");

	}

	public void update_rates_and_sold_out_dates() throws Exception {

		normalwait(3000);
		jsClick(updateBtn);

	}

	public void click_rates_and_inventory_button() throws Exception {

		normalwait(3000);
		jsClick(groupBooking);

	}

	public void reservation_button() throws Exception {

		normalwait(3000);
		jsClick(ReservationsBtn);

	}

	public void group_booking_revation_list() throws Exception {

		normalwait(3000);
		String reservationidtxt = getElementText(reservationid);
		elementSendKeys(searchtxtbox, reservationidtxt);

		normalwait(3000);
		jsClick(reservationid);

		navigateBack();

		normalwait(3000);
		jsClick(filterBtn);

		drpdwn(property_Drpdwn, "130");

		normalwait(3000);
		findbyXpath("(//input[@placeholder='Select From and To dates'])[1]").click();
		driver.findElement(By.xpath("(//span[text()='1'])[1]")).click();

		normalwait(3000);
		driver.findElements(By.xpath("//table[@class='days weeks']//td"));
		driver.findElement(By.xpath("(//span[text()='25'])[1]")).click();

		normalwait(3000);
		jsClick(clearFilterBtn);

	}

}
