package org.pageobject;

/*
* 
* Parkroll_BE_CustomBooking.java created on 08-09-2023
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

public class Parkroll_BE_CustomBooking extends FunctionalLibrary {

	@FindBy(xpath = "(//a[text()='Custom Booking'])[1]")
	public WebElement CustomBooking;

	@FindBy(xpath = "(//a[text()='Reservation '])[1]")
	public WebElement Reservation;

	@FindBy(xpath = "//button[@aria-controls='dropdown-config']")
	public WebElement filterBtn;

	@FindBy(xpath = "(//select[@class='form-control ng-untouched ng-pristine ng-valid'])[1]")
	public WebElement property_Drpdwn;

	@FindBy(xpath = "//tbody/tr[1]/td[1]/a/strong")
	public WebElement reservationid;

	@FindBy(xpath = "//input[@aria-controls='parkingtable']")
	public WebElement searchTxtbox;

	@FindBy(xpath = "(//a[text()=' Offline Booking '])[1]")
	public WebElement offlineBooking;

	String searchId;

	public WebDriver driver;

	public Parkroll_BE_CustomBooking(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void custom_booking_page() throws Exception {

		normalwait(3000);
		jsClick(CustomBooking);

		normalwait(3000);
		jsClick(Reservation);

	}

	public void filter_and_select_property() throws Exception {

		normalwait(3000);
		jsClick(filterBtn);

		drpdwn(property_Drpdwn, "118");

		normalwait(3000);
		findbyXpath("(//input[@placeholder='Select From and To dates'])[1]").click();
		driver.findElement(By.xpath("(//span[text()='1'])[1]")).click();

		normalwait(3000);
		driver.findElements(By.xpath("//table[@class='days weeks']//td"));
		driver.findElement(By.xpath("(//span[text()='25'])[1]")).click();

	}

	public void valid_reservation_id() {

		normalwait(3000);

		try {

			searchId = getElementText(reservationid);
			elementSendKeys(searchTxtbox, searchId);

		} catch (Exception e) {

			System.out.println("Unable to send reservation id");
		}

	}

	public void click_reservation_id_and_validate_online_booking() throws Exception {

		normalwait(3000);
		jsClick(reservationid);

	}

	public void offline_booking_button() throws Exception {

		navigateBack();
		normalwait(3000);
		jsClick(offlineBooking);

	}

	public void validate_filter_and_select_property_of_offline_booking() {

		try {

			normalwait(3000);
			jsClick(filterBtn);

			drpdwn(property_Drpdwn, "118");

			normalwait(3000);
			findbyXpath("(//input[@placeholder='Select From and To dates'])[1]").click();
			driver.findElement(By.xpath("(//span[text()='1'])[1]")).click();

			normalwait(3000);
			driver.findElements(By.xpath("//table[@class='days weeks']//td"));
			driver.findElement(By.xpath("(//span[text()='25'])[1]")).click();

		} catch (Exception e) {
			System.out.println("Unable to select in filter");
		}

	}

	public void search_valid_reservation_id_of_offline_booking() throws Exception {

		normalwait(3000);
		try {

			searchId = getElementText(reservationid);
			elementSendKeys(searchTxtbox, searchId);

		} catch (Exception e) {

			System.out.println("Unable to send reservation id");
		}

	}

	public void click_reservation_id_and_validate_offline_booking() throws Exception {

		normalwait(3000);
		jsClick(reservationid);

	}

}
