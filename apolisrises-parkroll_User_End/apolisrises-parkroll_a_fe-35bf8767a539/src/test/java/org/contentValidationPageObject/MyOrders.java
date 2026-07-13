package org.contentValidationPageObject;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/*
* 
* MyOrders.java created on 17-07-2022
* 
* @author ID-0942
* 
*/
public class MyOrders extends FunctionalLibrary{
	
	/*
	* 
	* Register.java created on 17-07-2022
	* 
	* @author ID-0942
	* @elements
	*/
	
	@FindBy(xpath = "//input[@placeholder='Search']")
	public WebElement Search;
	
	@FindBy(xpath = "//button[@class='btn btn-action dropdown-toggle']")
	public WebElement Select;
	
	@FindBy(xpath = "//li[text()='Cancel']")
	public WebElement Cancel;
	
	@FindBy(xpath = "//textarea[@placeholder='Please let us know the reason for cancellation']")
	public WebElement CancelTxtBox;
	
	@FindBy(xpath = "//button[text()='Yes']")
	public WebElement Yes;
	
	@FindBy(xpath = "//span[text()='Logout']")
	public WebElement Logout;
	
	public WebDriver driver;


	public MyOrders(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	public void landingPage() throws Exception {
		
		gettitle();
		
		screenShot();

	}
	
	public void searchbookingorder() throws Exception {
		
		elementSendKeys(Search, "n3KpKBaPV");
		
		
		screenShot();
	}
	
	public void cancelButton() throws Exception {
		
		normalwait(3000);
		jsClick(Select);
		
		screenShot();
		
		normalwait(3000);
		jsClick(Cancel);
		
		elementSendKeys(CancelTxtBox, "Test");
		
		screenShot();
		
		normalwait(3000);
		jsClick(Yes);

	}
	
	public void logoutButton() throws Exception {
		
		normalwait(3000);
		jsClick(Logout);

	}

}
