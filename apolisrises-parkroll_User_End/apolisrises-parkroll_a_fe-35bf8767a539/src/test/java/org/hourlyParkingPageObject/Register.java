package org.hourlyParkingPageObject;
/*
* 
* Register.java created on 12-06-2022
* 
* @author ID-0942
* 
*/
import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class Register extends FunctionalLibrary {

	public WebDriver driver;


	public Register(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}


	public void browser() throws Exception {

		browserLaunch("chrome");

		launchURL("https://parcnroll.com/");

	}

	public void loginBtn() throws Exception {

		normalwait(3000);

		jsElementClick(
				"/html/body/app-root/div/app-layout-web/app-header/header/nav/div/div[2]/app-nav-bar/ul/li[5]/a");

	}

	public void registerInstantly() throws Exception {
		normalwait(3000);
		jsElementClick("//a[text()='No account yet? Register Instantly']");

	}

	public void registrationDetails() throws Exception {
		normalwait(3000);
		WebElement firstName = findbyXpath("//input[@placeholder='First Name']");
		String fName = getData("Signup", 1, 0);
		elementSendKeys(firstName, fName);
		
		WebElement lastName = findbyXpath("//input[@placeholder='Last Name']");
		String lName = getData("Signup", 1, 1);
		elementSendKeys(lastName, lName);
		
		WebElement phoneNumber = findbyXpath("//input[@placeholder='+1 201-555-0123']");
		String phNumber = getData("Signup", 1, 2);
		elementSendKeys(phoneNumber, phNumber);
		
		WebElement emailAddress = findbyXpath("//input[@placeholder='name@mail.com']");
		String email = getData("Signup", 1, 3);
		elementSendKeys(emailAddress, email);
		 
		WebElement Password = findbyXpath("//input[@formcontrolname='password']");
		String pass = getData("Signup", 1, 4);
		elementSendKeys(Password, pass);

		WebElement conPassword = findbyXpath("//input[@formcontrolname='password_confirmation']");
		String cPass = getData("Signup", 1, 5);
		elementSendKeys(conPassword, cPass);
		
		screenShot();
		
	}
	
	public void createAccount() throws Exception {
	
		jsElementClick("//button[text()='Create Account']");

	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
