package org.hourlyParkingPageObject;

/*
* 
* ManhattanPropery_HourlyBooking.java created on 12-06-2022
* 
* @author ID-0942
* 
*/
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManhattanPropery_HourlyBooking extends FunctionalLibrary {

	@FindBy(xpath = "(//input[@formcontrolname='location_address'])[1]")
	public WebElement location;

	@FindBy(xpath = "//a[@class='logo']")
	public WebElement parkroll;

	@FindBy(xpath = "(//span[text()='Let’s Roll'])[1]")
	public WebElement letsRoll;

	@FindBy(xpath = "(//button[@class='popover_btn_type'])[1]")
	public WebElement arriveAfter;

	@FindBy(xpath = "//*[@id=\"ngb-popover-0\"]/div[2]/div/div/div[1]/div[1]/div/bs-datepicker-inline/bs-datepicker-inline-container/div/div/div/div/bs-days-calendar-view/bs-calendar-layout/div[2]/table/tbody/tr[4]/td[7]/span")
	public WebElement arriveAfterDate;

	@FindBy(xpath = "(//button[@class='popover_btn_type'])[2]")
	public WebElement exitBefore;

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

	@FindBy(xpath = "//span[@class='highlight']")
	public WebElement confirmation;
	
	@FindBy(xpath = "(//button[text()='Book Now'])[1]")
	public WebElement bkBtnwait;

	public WebElement confirmationId;

	public WebDriver driver;

	public ManhattanPropery_HourlyBooking(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void parkrollhomepagebtn() throws Exception {

		try {
			waitUntilElementVisibility(parkroll);
			Thread.sleep(5000);
			jsClick(parkroll);
			System.out.println("click success");
			screenShot();
		} catch (Exception e) {
			System.out.println("click unsuccess");
		}
	}

	public void enterLocation() throws Exception {
		
		try {
			Thread.sleep(8000);
			elementSendKeys(location, "Manhattan");
			
		

		} catch (Exception e) {
			System.out.println("Unable to enter location");
		}

		try {

			normalwait(10000);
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
		Thread.sleep(10000);
		jsClick(letsRoll);

	}

	public void changeArrivalafterandExitbeforeDate() throws Exception {

		Thread.sleep(10000);
		findbyXpath("(//button[@class='popover_btn_type'])[1]").click();
		driver.findElements(By.xpath("//table[@class='days weeks']//td"));
		driver.findElement(By.xpath("//span[text()='15']")).click();
		
		Thread.sleep(8000);
		findbyXpath("(//button[@class='popover_btn_type'])[2]").click();
		driver.findElements(By.xpath("//table[@class='days weeks']//td"));
		driver.findElement(By.xpath("//span[text()='15']")).click();
		

		Thread.sleep(8000);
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

	public void courtyardEdgeWaterBooknowBtn() throws Exception {
		
		screenShot();
		
		Thread.sleep(10000);
		jsElementClick("/html/body/app-root/div/app-layout-web/div/app-parking-search-layout/div/div[2]/div[1]/app-parking-property-view/div[2]/div/div[1]/div/div[2]/div[4]/div[2]/button");

	}

	public void propertyDetailsandBookNowBtn() throws Exception {
		
		screenShot();

		Thread.sleep(10000);
		jsElementClick("(//button[text()='Book Now'])[4]");

	}

	public void proceedButton() throws Exception {
		
		screenShot();

		Thread.sleep(8000);
		jsElementClick("//button[text()='Proceed to Checkout']");
	}

	public void billingDetail() throws Exception {

		Thread.sleep(3000);
		elementSendKeys(licensePlate, "5");
		
		screenShot();

		Thread.sleep(5000);
		jsElementClick("//button[text()='Proceed to Pay']");

		
		Thread.sleep(10000);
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
	}

	public void payButton() throws Exception {

		Thread.sleep(5000);

		jsElementClick("//button[@id='submit']");
	}

	public void confirmationID() throws Exception {
		Thread.sleep(3000);
//		 String confirmationId = getElementText(confirmation);
//		System.out.println(confirmationId);
//		
//		screenShot();
		
	}

}
