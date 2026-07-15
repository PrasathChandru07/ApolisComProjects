package org.hourlyParkingPageObject;
/*
* 
* Login.java created on 24-05-2022
* 
* @author ID-0942
* 
*/
import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class Login extends FunctionalLibrary {

	public WebDriver driver;

//	@FindBy(xpath  = "//label[@class='checkbox_text']")
//	public WebElement stayChekBox;

	public Login(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void browser() throws Exception {

		browserLaunch("chrome");

		launchURL("https://parcnroll.com/");
		
		screenShot();

	}

	public void login() throws Exception {

		normalwait(3000);

		jsElementClick(
				"/html/body/app-root/div/app-layout-web/app-header/header/nav/div/div[2]/app-nav-bar/ul/li[5]/a");
	}

	public void enterValidCredentials() throws Exception {

		WebElement emailAddress = findbyXpath("//input[@placeholder='name@mail.com']");
		String email = getData("Login", 1, 0);
		elementSendKeys(emailAddress, email);

		WebElement Password = findbyXpath("//input[@formcontrolname='password']");
		String pass = getData("Login", 1, 1);
		elementSendKeys(Password, pass);
		
		
		screenShot();

	}

	public void clickontheStaysignedincheckbox() throws Exception {

		jsElementClick("//label[@class='checkbox_text']");

	}

	public void signInBtn() throws Exception {
		
		jsElementClick("//button[@class='btn btn_cmn']");
		
		gettitlelogin();

	}

}
