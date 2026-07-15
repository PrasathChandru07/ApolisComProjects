package org.pageobject;

/*
* 
* Parkroll_BE_Reservations.java created on 11-08-2023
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

public class Parkroll_BE_Reservations extends FunctionalLibrary {

	@FindBy(xpath = "(//a[text()='Reservations '])[1]")
	public WebElement reservations;

	@FindBy(xpath = "//tbody/tr[1]/td[1]/a/strong")
	public WebElement reservationid;

	@FindBy(xpath = "//table/tbody/tr/td[11]/i[1]")
	public WebElement emailNotification;

	@FindBy(xpath = "//button[text()='Yes']")
	public WebElement YesBtn;

	@FindBy(xpath = "//div[@aria-label='Mail sent successfully!']")
	public WebElement popup;

	@FindBy(xpath = "//button[@aria-label]//span[text()='×']")
	public WebElement closeBtn;

	@FindBy(xpath = "//input[@aria-controls='parkingtable']")
	public WebElement searchTxtbox;

	@FindBy(xpath = "//tbody/tr[1]/td[12]/a/strong[text()='Refund Reservation?']")
	public WebElement RefundReservation;

	@FindBy(xpath = "//table/tbody/tr/td/input")
	public WebElement refundAmt;

	@FindBy(xpath = "(//table/tbody/tr/td//strong[text()='Refund Reservation?'])[2]")
	public WebElement RefundReservation2;

	@FindBy(xpath = "//textarea[@placeholder='Reason for Refund']")
	public WebElement reasonTxtBox;

	@FindBy(xpath = "//div[@aria-label='Refunded successfully!']")
	public WebElement refundReservationPopup;

	@FindBy(xpath = "//tbody/tr[1]/td[12]/a/strong[text()='Cancel Reservation?']")
	public WebElement cancelReservation;

	@FindBy(xpath = "//table/tbody/tr/td[11]/a//strong")
	public WebElement cancelReservationBtn;

	@FindBy(xpath = "//div[@aria-label='Cancelled successfully!']")
	public WebElement cancelReservationPopup;

	@FindBy(xpath = "//textarea[@placeholder='Reason for Cancel']")
	public WebElement reasonforCancelTxtBox;

	@FindBy(xpath = "//table/tbody/tr/td[12]/a//span")
	public WebElement viewBtn;

	@FindBy(xpath = "//button[@aria-controls='dropdown-config']")
	public WebElement filterBtn;

	@FindBy(xpath = "(//select[@class='form-control ng-untouched ng-pristine ng-valid'])[1]")
	public WebElement property_Drpdwn;

	@FindBy(xpath = "//button[@class='btn btn-sm btn-clear']")
	public WebElement clearBtn;
	
	@FindBy(xpath = "(//button[@aria-label]//span[text()='×'])[2]")
	public WebElement closeviewBtn;

	public WebDriver driver;

	String searchId;

	public Parkroll_BE_Reservations(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void reservation_Page() throws Exception {

		jsClick(reservations);

	}

	public void reservation_id() throws Exception {

		normalwait(3000);
		jsClick(reservationid);

	}

	public void click_email_notification_button() throws Exception {

		normalwait(3000);
		jsClick(emailNotification);

		normalwait(3000);
		jsClick(YesBtn);

	}

	public void get_success_toaster() {

		normalwait(8000);
		popupVerify(popup);
	}

	public void search_reservation_id() throws Exception {

		normalwait(3000);
		jsClick(closeBtn);

		searchId = getElementText(reservationid);
		elementSendKeys(searchTxtbox, searchId);

	}

	public void click_refund_reservation_button() throws Exception {

		normalwait(3000);
		jsClick(RefundReservation);

	}

	public void enter_refund_amount() throws Exception {

		normalwait(3000);
		elementClear(refundAmt);
		elementSendKeys(refundAmt, "5");

	}

	public void click_refund_reservation_button_for_refund() throws Exception {

		normalwait(3000);
		jsClick(RefundReservation2);

		normalwait(5000);
		elementSendKeys(reasonTxtBox, "Refund reservation reason");

		normalwait(3000);
		jsClick(YesBtn);

		normalwait(3000);
		popupVerify(refundReservationPopup);

	}

	public void search_other_reservation_id() throws Exception {

		elementClear(searchTxtbox);

		normalwait(3000);
		elementSendKeys(searchTxtbox, searchId);

	}

	public void click_cancel_reservation_button() throws Exception {

		normalwait(3000);
		jsClick(cancelReservation);

	}

	public void enter_cancellation_amount() throws Exception {

		normalwait(3000);
		elementClear(refundAmt);
		elementSendKeys(refundAmt, "5");

	}

	public void cancel_reservation_button() throws Exception {

		normalwait(3000);
		jsClick(cancelReservationBtn);

		normalwait(5000);
		elementSendKeys(reasonforCancelTxtBox, "Cancel reservation reason");

		normalwait(3000);
		jsClick(YesBtn);

		normalwait(3000);
		popupVerify(cancelReservationPopup);

		normalwait(3000);
		jsClick(reservationid);

		normalwait(3000);
		jsClick(viewBtn);
		
		normalwait(3000);
		jsClick(closeviewBtn);
		
		jsClick(closeBtn);
	}

	public void click_filter_button() throws Exception {

		normalwait(3000);
		jsClick(filterBtn);

	}

	public void enter_required_details() throws Exception {

		drpdwn(property_Drpdwn, "8");

		normalwait(3000);
		findbyXpath("(//input[@placeholder='Select From and To dates'])[1]").click();
		driver.findElement(By.xpath("(//span[text()='1'])[1]")).click();

		normalwait(3000);
		driver.findElements(By.xpath("//table[@class='days weeks']//td"));
		driver.findElement(By.xpath("(//span[text()='25'])[1]")).click();

		jsClick(filterBtn);

		normalwait(3000);
		drpdwn(property_Drpdwn, "2");

	}

	public void click_clear_button() throws Exception {

		normalwait(3000);
		jsClick(clearBtn);

	}

}
