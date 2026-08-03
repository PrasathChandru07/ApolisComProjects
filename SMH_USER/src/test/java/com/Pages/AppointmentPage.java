package com.Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AppointmentPage {

	WebDriver driver;
	WebDriverWait wait;

	public AppointmentPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	// ===========================
	// Header Menu
	// ===========================

	private By appointmentMenu = By.xpath("//a[normalize-space()='Appointment']");

	// ===========================
	// Locators
	// ===========================

	private By specialist = By.id("specialist");
	private By doctor = By.xpath("//select[@id='doctor']");
	private By shift = By.id("global_shift");
	private By date = By.id("datepicker_input");
	private By timeSlots = By.xpath("//div[@id='slot_4']");
	private By message = By.xpath("//textarea[@name='message']");
	private By alternateAddress = By.xpath("//textarea[contains(@id,'custom_fields')]");

	@SuppressWarnings("unused")
	private By bookAppointmentBtn = By.xpath("//button[@id='appt-book-btn']");

	private By name = By.xpath("//input[@name='patient_name']");
	private By email = By.xpath("//input[@name='email']");
	// private By gender = By.id("//input[@name='gender']");
	private By phone = By.xpath("//input[@name='phone']");
	@SuppressWarnings("unused")
	private By CompletepageBookAppointmentBtn = By.xpath("//button[@onclick='submitAppointment()']");
	private By myAppointment = By.xpath("//h3[@class='card-title mb-0']");

	// ===========================
	// Click Appointment Menu
	// ===========================

	public void clickAppointmentMenu() {

		WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(appointmentMenu));

		menu.click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(specialist));
	}

	// ===========================
	// Select Specialist
	// ===========================

	public void selectSpecialist(String specialistName) {

		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(specialist));

		Select select = new Select(element);
		select.selectByVisibleText(specialistName);
	}

	// ===========================
	// Select Doctor
	// ===========================

	public void selectDoctor(String doctorName) {

		wait.until(ExpectedConditions.elementToBeClickable(doctor));

		Select doctorDropdown = new Select(driver.findElement(doctor));

		wait.until(driver -> doctorDropdown.getOptions().size() > 1);

		doctorDropdown.selectByVisibleText(doctorName);
	}

	// ===========================
	// Select Shift
	// ===========================

	public void selectShift(String shiftName) {

		Select select = new Select(driver.findElement(shift));
		select.selectByVisibleText(shiftName);
	}

	// ===========================
	// Select Appointment Date
	// ===========================

	public void selectDate(String appointmentDate) {

		WebElement txtDate = driver.findElement(date);

		txtDate.sendKeys(Keys.CONTROL + "a");
		txtDate.sendKeys(Keys.DELETE);

		txtDate.sendKeys(appointmentDate);
		txtDate.sendKeys(Keys.ENTER);
	}

	// ===========================
	// Select Time Slot
	// ===========================

	public void selectTime(String slotTime) {

		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(timeSlots));

		List<WebElement> slots = driver.findElements(timeSlots);

		for (WebElement slot : slots) {

			if (slot.getText().trim().equalsIgnoreCase(slotTime)) {

				wait.until(ExpectedConditions.elementToBeClickable(slot));

				slot.click();
				break;
			}
		}
	}

	// ===========================
	// Enter Appointment Message
	// ===========================

	public void enterMessage(String msg) {

		WebElement txtMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(message));

		txtMessage.clear();
		txtMessage.sendKeys(msg);
	}

	// ===========================
	// Alternate Address
	// ===========================

	public void enterAlternateAddress(String address) {

		WebElement txtAddress = wait.until(ExpectedConditions.visibilityOfElementLocated(alternateAddress));

		txtAddress.clear();
		txtAddress.sendKeys(address);
	}

	// ===========================
	// Click Book Appointment
	// ===========================

	public void clickBookAppointment() throws InterruptedException {

		WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("appt-book-btn")));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", button);

		Thread.sleep(1000);

		try {
			button.click();
		} catch (Exception e) {

			JavascriptExecutor js = (JavascriptExecutor) driver;

			Object element = js.executeScript("return document.elementFromPoint(arguments[0], arguments[1]);",
					button.getRect().getX() + button.getRect().getWidth() / 2,
					button.getRect().getY() + button.getRect().getHeight() / 2);

			System.out.println("Element covering button = " + element);

			throw e;
		}
	}

	// ===========================
	// Patient Details
	// ===========================

	public void patientDetails(String patientName, String patientEmail, String patientPhone) {

		WebElement txtName = wait.until(ExpectedConditions.visibilityOfElementLocated(name));

		txtName.clear();
		txtName.sendKeys(patientName);

		WebElement txtEmail = driver.findElement(email);
		txtEmail.clear();
		txtEmail.sendKeys(patientEmail);

		// Select genderDropdown = new Select(driver.findElement(gender));
		// genderDropdown.selectByVisibleText(patientGender);

		WebElement txtPhone = driver.findElement(phone);
		txtPhone.clear();
		txtPhone.sendKeys(patientPhone);
	}

	// ===========================
	// Click Book Appointment
	// ===========================

	public void clickCompletepageBookAppointmentBtn() throws InterruptedException {

		WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("modal-submit-btn")));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", button);

		Thread.sleep(1000);

		try {
			button.click();
		} catch (Exception e) {

			JavascriptExecutor js = (JavascriptExecutor) driver;

			Object element = js.executeScript("return document.elementFromPoint(arguments[0], arguments[1]);",
					button.getRect().getX() + button.getRect().getWidth() / 2,
					button.getRect().getY() + button.getRect().getHeight() / 2);

			System.out.println("Element covering button = " + element);

			throw e;
		}
	}

	// ===========================
	// Success Message
	// ===========================

	public String getSuccessMessage() {

		return wait.until(ExpectedConditions.visibilityOfElementLocated(myAppointment)).getText();
	}

}