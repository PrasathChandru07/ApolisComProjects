package org.contentValidationPageObject;

import java.io.FileNotFoundException;
import java.io.PrintStream;

/*
* 
* ExtendParking.java created on 22-06-2022
* 
* @author ID-0942
* 
*/
import org.baseclass.FunctionalLibrary;
import org.hourlyParkingPageObject.ManhattanPropery_HourlyBooking;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ExtendParking extends FunctionalLibrary {

	@FindBy(xpath = "//a[@id='extend-parking']")
	public WebElement extendParking;

	@FindBy(xpath = "//input[@placeholder='Last Name']")
	public WebElement lastName;

	@FindBy(xpath = "//input[@placeholder='Reservation Confirmation ID']")
	public WebElement reservationConfirmationId;

	@FindBy(xpath = "//span[@class='highlight']")
	public WebElement confirmation;

	String confirmationId;

	@FindBy(xpath = "//button[text()='Extend Parking']")
	public WebElement extendParkingBtn;

	@FindBy(xpath = "//input[@placeholder='License plate']")
	public WebElement licensePlate;

	@FindBy(xpath = "(//input[@class='InputElement is-empty Input Input--empty'])[1]")
	public WebElement cardNumber;

	@FindBy(xpath = "//input[@class='InputElement is-empty Input Input--empty']")
	public WebElement expiryMonthYear;

	@FindBy(xpath = "//input[@class='InputElement is-empty Input Input--empty']")
	public WebElement cvc;

	@FindBy(xpath = "//input[@class='InputElement is-empty Input Input--empty']")
	public WebElement zip;

	ManhattanPropery_HourlyBooking m;

	public WebDriver driver;

	public ExtendParking(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

		m = new ManhattanPropery_HourlyBooking(driver);
	}

	public void ExtendParkingBtn() throws Exception {

		Thread.sleep(3000);
		confirmationId = getElementText(confirmation);
		System.out.println(confirmationId);

		try {

			PrintStream ps = new PrintStream("D:\\demo.txt" + "D:\\demo1.pdf");
			System.setOut(ps);
			ps.print(confirmationId);

		} catch (FileNotFoundException e) {
			System.out.println(e);
		}

		Thread.sleep(5000);
		jsClick(extendParking);

	}

	public void EnterDataforExtendPaeking() throws Exception {

		Thread.sleep(5000);
		elementSendKeys(lastName, "prasath");

		Thread.sleep(5000);
		elementSendKeys(reservationConfirmationId, confirmationId);

		Thread.sleep(5000);
		findbyXpath("//input[@placeholder='Today']").click();
		driver.findElements(By.xpath("//table[@class='days weeks']//td"));
		driver.findElement(By.xpath("//span[text()='17']")).click();

		Thread.sleep(5000);
		findbyXpath("//div[@class='ng-input']").click();
		driver.findElements(By.xpath("//div[@class='ng-dropdown-panel-items scroll-host']//div"));
		jsElementClick("//span[text()='04:00 PM']");

	}

	public void ClickExtendParkingBtn() throws Exception {

		screenShot();
		Thread.sleep(5000);
		jsClick(extendParkingBtn);

	}

	public void BillingDetailsAndPreceedOnPayBtn() throws Exception {

		Thread.sleep(3000);
		elementSendKeys(licensePlate, "5");
		
		screenShot();

		Thread.sleep(5000);
		jsElementClick("//button[text()='Proceed to Pay']");

	}

	public void BillingDetailsAndPayNowBtn() throws Exception {

		Thread.sleep(8000);
		iframeCount("iframe");
		switchToFrame(0);
		elementSendKeys(cardNumber, "4242424242424242");

		elementSendKeys(expiryMonthYear, "1225");
		Thread.sleep(3000);

		elementSendKeys(cvc, "123");
		Thread.sleep(3000);

		elementSendKeys(zip, "55652");
		defaultContent();
		
		screenShot();

		Thread.sleep(5000);

		jsElementClick("//button[@id='submit']");

	}

	public void GetConfirmationId() throws Exception {

		Thread.sleep(3000);
		confirmationId = getElementText(confirmation);
		System.out.println(confirmationId);
		
		screenShot();

	}

}
