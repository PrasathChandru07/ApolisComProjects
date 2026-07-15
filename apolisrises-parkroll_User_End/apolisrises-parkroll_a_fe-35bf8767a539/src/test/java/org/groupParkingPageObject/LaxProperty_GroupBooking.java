package org.groupParkingPageObject;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LaxProperty_GroupBooking extends FunctionalLibrary{
	


	@FindBy(xpath = "(//input[@formcontrolname='location_address'])[3]")
	public WebElement location;

	@FindBy(xpath = "//a[@class='logo']")
	public WebElement parkroll;
	
	@FindBy(xpath = "(//span[text()='Group'])")
	public WebElement GroupParking;

	@FindBy(xpath = "(//button[@class='btn btn_cmn'])[3]")
	public WebElement letsRoll;

	@FindBy(xpath = "(//button[@class='popover_btn_type'])[1]")
	public WebElement arriveAfter;

	@FindBy(xpath = "//*[@id=\"ngb-popover-0\"]/div[2]/div/div/div[1]/div[1]/div/bs-datepicker-inline/bs-datepicker-inline-container/div/div/div/div/bs-days-calendar-view/bs-calendar-layout/div[2]/table/tbody/tr[4]/td[7]/span")
	public WebElement arriveAfterDate;

	@FindBy(xpath = "(//button[@class='popover_btn_type'])[2]")
	public WebElement exitBefore;
	
	@FindBy(xpath = "(//input[@formcontrolname='bookingSpots'])[1]")
	public WebElement spots1;
	
	@FindBy(xpath = "(//input[@formcontrolname='bookingSpots'])[2]")
	public WebElement spots2;
	
	@FindBy(xpath = "(//input[@formcontrolname='bookingSpots'])[3]")
	public WebElement spots3;

	@FindBy(xpath = "//input[@placeholder='License plate']")
	public WebElement licensePlate;

	@FindBy(xpath = "//input[@placeholder='Coupon Code']")
	public WebElement coupenCode;

	@FindBy(xpath = "//div[@class='fl_submit']")
	public WebElement letsRoll1;

	@FindBy(xpath = "(//input[@class='InputElement is-empty Input Input--empty'])[1]")
	public WebElement cardNumber;

	@FindBy(xpath = "//input[@class='InputElement is-empty Input Input--empty']")
	public WebElement expiryMonthYear;

	@FindBy(xpath = "//input[@class='InputElement is-empty Input Input--empty']")
	public WebElement cvc;

	@FindBy(xpath = "//input[@class='InputElement is-empty Input Input--empty']")
	public WebElement zip;

	@FindBy(xpath = "//h6[text()='Reservation confirmation Id: ']")
	public WebElement confirmation;

	public WebDriver driver;

	public LaxProperty_GroupBooking(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void parkrollhomepagebtn() throws Exception {

		try {
			waitUntilElementVisibility(parkroll);
			Thread.sleep(5000);
			jsClick(parkroll);
			
			jsClick(GroupParking);
			System.out.println("click success");
		} catch (Exception e) {
			System.out.println("click unsuccess");
		}
	}

	public void enterLocation() throws Exception {

		elementSendKeys(location, "LAX");

		try {

			normalwait(5000);
			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);

			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			System.out.println(" success");

		} catch (Exception e) {
			System.out.println(" unsuccess");
		}
		
		screenShot();

		Thread.sleep(5000);
		jsClick(letsRoll);

	}

	public void changeArrivalafterandExitbeforeDate() throws Exception {

		Thread.sleep(10000);
		findbyXpath("(//button[@class='popover_btn_type'])[1]").click();
		driver.findElements(By.xpath("//table[@class='days weeks']//td"));
		driver.findElement(By.xpath("//span[text()='17']")).click();

		Thread.sleep(10000);
		findbyXpath("(//button[@class='popover_btn_type'])[2]").click();
		driver.findElements(By.xpath("//table[@class='days weeks']//td"));
		driver.findElement(By.xpath("//span[text()='17']")).click();

		Thread.sleep(10000);
		driver.findElements(By.xpath("//div[@class='time_only_scroller']//li"));
		jsElementClick("//span[text()='04:00 PM']");

		jsElementClick("//div[@class='cal_close_inner']");

		try {
			Thread.sleep(5000);

			jsElementClick("//button[text()='Let’s Roll']");
			System.out.println(" click");
		} catch (Exception e) {
			System.out.println("not click");
		}

	}

	public void hotelfigueroaBooknowBtn() throws Exception {
		
		screenShot();
		Thread.sleep(10000);
		jsElementClick("(//button[text()='Book Now'])[1]");

	}

	public void propertyDetailsandBookNowBtn() throws Exception {
		
		screenShot();
		Thread.sleep(10000);
		jsElementClick("(//button[text()='Book Now'])[5]");

	}
	
	public void enterSpots() throws Exception {
		
		try {
			
			elementSendKeys(spots1, "10");
			
		} catch (Exception e) {
			System.out.println("spot not available");
		}
		try {
			
			elementSendKeys(spots2, "10");
			
		} catch (Exception e) {
			System.out.println("spot not available");
		}
		
		try {
			
			elementSendKeys(spots3, "10");
			
		} catch (Exception e) {
			System.out.println("spot not available");
		}
		
		
		
	}

	public void proceedButton() throws Exception {
		
		screenShot();
		Thread.sleep(10000);
		jsElementClick("//button[@type='submit']");
	}

	public void billingDetail() throws Exception {

		Thread.sleep(10000);
		jsElementClick("//button[text()='Proceed to Pay']");

		Thread.sleep(10000);
		iframeCount("iframe");
		switchToFrame(0);
		elementSendKeys(cardNumber, "4242424242424242");

		elementSendKeys(expiryMonthYear, "1225");
		Thread.sleep(5000);

		elementSendKeys(cvc, "123");
		Thread.sleep(5000);


		elementSendKeys(zip, "55652");
		defaultContent();
		
		screenShot();
	}

	public void payButton() throws Exception {
		Thread.sleep(5000);

		jsElementClick("//button[@id='submit']");

	}

	public void confirmationID() throws Exception {
		Thread.sleep(3000);
		String confirmationId = getElementText(confirmation);
		System.out.println(confirmationId);
		
		screenShot();
	}









}
