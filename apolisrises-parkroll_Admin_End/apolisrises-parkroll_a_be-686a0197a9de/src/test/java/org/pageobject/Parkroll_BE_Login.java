package org.pageobject;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/*
* 
* Parkroll_BE_Login.java created on 09-08-2023
* 
* @author ID-0942
* 
*/

public class Parkroll_BE_Login extends FunctionalLibrary{
	
	@FindBy(xpath= "//input[@formcontrolname='email']")
	public WebElement emailId;
	
	@FindBy(xpath= "//input[@formcontrolname='password']")
	public WebElement Password;
	
	@FindBy(xpath= "//label[@for='styled-checkbox-1']")
	public WebElement checkBox;
	
	@FindBy(xpath= "//div[@aria-label='Login successful']")
	public WebElement LoginSuccessMsg;
	
	
	public WebDriver driver;
	
	public Parkroll_BE_Login(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	public void browser_Launch() throws Exception {

		browserLaunch("chrome");
		
		launchURL("https://admin.parcnroll.com/wgiacm");

	}
	
	public void enter_Login_Credentials() throws Exception {
		
		normalwait(3000);
		WebElement emailId = findbyXpath("//input[@formcontrolname='email']");
		String email = getData("Login Credentials", 1, 0);
		elementSendKeys(emailId, email);

		WebElement Password = findbyXpath("//input[@formcontrolname='password']");
		String pass = getData("Login Credentials", 1, 1);
		elementSendKeys(Password, pass);
		
	}
	
	public void click_Submit_Button() throws Exception {

		normalwait(5000);
		jsElementClick("//label[@for='styled-checkbox-1']");
//		screenShot();
		
		jsElementClick("//button[text()='Submit']");
		
	}
	
	public void get_Sucessful_Toaster() throws Exception {
		
		normalwait(15000);
//		screenShot();
		
	}
}
