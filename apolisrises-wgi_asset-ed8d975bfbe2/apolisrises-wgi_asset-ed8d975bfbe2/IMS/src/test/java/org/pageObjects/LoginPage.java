package org.pageObjects;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseClass {

	//public WebDriver driver;
	
	@FindBy(xpath = "//input[@placeholder='Username']")
	public WebElement txtusername;
	
	@FindBy(xpath = "//input[@type='password']")
	public WebElement txtpassword;
	
	@FindBy(xpath = "//span[contains(text(),'Login ')]")
	public WebElement btnlogin;
	
	@FindBy(xpath = "//button[@class='mat-focus-indicator form-submit form-field mat-button mat-stroked-button mat-button-base']")
	public WebElement logo;
	
	@FindBy(xpath ="//button[@class='mat-focus-indicator button-red btn-cmn mat-raised-button mat-button-base']")
	public WebElement btnclose;
	
	@FindBy(xpath = "//mat-icon[text()='close']/..")
	public WebElement popupClose;
	

	
	
	@FindBy(xpath = "//body[1]/div[2]/div[2]/div[1]/div[1]/div[1]/a[2]")
	public WebElement preventSubDivision;
	
	@FindBy(xpath = "//body[1]/div[2]/div[2]/div[1]/div[1]/div[1]/a[3]")
	public WebElement preventChecklist;
	
	@FindBy(xpath = "//body[1]/div[2]/div[2]/div[1]/div[1]/div[1]/a[4]")
	public WebElement preventGeneralClean;
	
	@FindBy(xpath = "//div[contains(text(),'Preventive Maintenance Status')]")
	public WebElement statusHeader;
	
	
	public LoginPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	public void verifyLogin() throws Exception {
		
		elementSendKeys(txtusername,"apoliswgiasset@gmail.com");
		elementSendKeys(txtpassword,"12345678");
		screenShot();
		elementClick(btnlogin);
		Thread.sleep(5000);
		elementClick(popupClose);
		Thread.sleep(2000);
	}
	
	
	/*
	 * @FindBy(xpath =
	 * "//mat-icon[text()='arrow_drop_down']/..//span[text()='Preventive Maintenance']"
	 * ) public WebElement preventDropdown;
	 * 
	 * @FindBy(xpath = "(//a[text()='Status'])[2]") public WebElement preventStatus;
	 * 
	 * public void navigate_to_pm_status() throws Exception {
	 * elementClick(preventDropdown); elementClick(preventStatus); }
	 */
	
	
}
