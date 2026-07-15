package org.contentValidationPageObject;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/*
* 
* Register.java created on 17-07-2022
* 
* @author ID-0942
* 
*/
public class ContactUs extends FunctionalLibrary{

	
	@FindBy(xpath = "//a[normalize-space()='Contact Us']")
	public WebElement contactus;
	
	@FindBy(xpath = "//input[@placeholder='First Name']")
	public WebElement FirstName;
	
	@FindBy(xpath = "//input[@placeholder='Last Name']")
	public WebElement LastName;
	
	@FindBy(xpath = "//input[@placeholder='name@mail.com']")
	public WebElement EmailAddress;
	
	@FindBy(xpath = "//input[@placeholder='+1 201-555-0123']")
	public WebElement PhoneNumber;
	
	@FindBy(xpath = "//textarea[@placeholder='Message']")
	public WebElement Message;
	
	@FindBy(xpath = "//button[text()='Send Message']")
	public WebElement sendMessage;
	
	
	public WebDriver driver;


	public ContactUs(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	public void Contactuspage() throws Exception {
		
		normalwait(5000);
		jsClick(contactus);
		
		screenShot();
		
	}
	
	public void userinformation() throws Exception {
		
		normalwait(3000);
		elementSendKeys(FirstName, "Apolis");
		
		elementSendKeys(LastName, "Apolis");
		
		elementSendKeys(EmailAddress, "Apolistesting@gmail.com");
		
		normalwait(3000);
		elementSendKeys(PhoneNumber, "12345678900");
		
		elementSendKeys(Message, "Test");
		
		screenShot();
		

	}
	
	public void submitbutton() throws Exception {
		
		normalwait(3000);
		jsClick(sendMessage);

	}
}
