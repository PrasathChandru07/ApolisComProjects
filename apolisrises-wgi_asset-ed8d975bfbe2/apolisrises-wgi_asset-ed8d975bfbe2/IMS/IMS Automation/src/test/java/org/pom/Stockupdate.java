package org.pom;

import org.baseclass.Baseclass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

public class Stockupdate extends Baseclass {
	
	

	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='IMS ']")
	public WebElement IMSDrpDwn;

	@FindBy(xpath = "(//a[text()='Stock Update'])[2]")
	public WebElement Stockupdate;

	@FindBy(xpath = "//mat-label[text()='Property ']/../../..//mat-select//div//div//div")
	public WebElement Property_DrpDwn;
	
	@FindBy(xpath = "//input[@type='number']")
	public WebElement Update_Quantity;
	
	@FindBy(xpath = "(//mat-icon[text()='update'])[1]")
	public WebElement Action;
	
	@FindBy(xpath = "//div[@aria-label='Stock updated successfully']")
	public WebElement Stock_updated_SuccessMsg;
	
	WebDriverWait wait = new WebDriverWait(driver, 10);
	
	public Stockupdate(WebDriver driver) {
		
		 this.driver = driver;
  		PageFactory.initElements(driver, this);
	}

	public void navigate_to_Stockupdate() throws Exception {
		

		normalwait(3000);
		elementClick(IMSDrpDwn);
		elementClick(Stockupdate);	
		
		
	}

	public void click_on_property1() throws Exception {
		normalwait(3000);
		
		Select_DrpDwn(Property_DrpDwn, "FAIRFIELD INN SACRAMENTO CAL EXPO");
		
	}

	public void give_the_details() throws Exception {
		
		elementSendKeys(Update_Quantity, "2");
		
	}

	public void click_on_update() throws Exception {
		
		elementClick(Action);
		
	}

	public void Stock_updated_SuccessMsg() throws Exception {
	
		wait.until(ExpectedConditions.visibilityOf(Stock_updated_SuccessMsg));
        Assert.assertTrue(Stock_updated_SuccessMsg.isDisplayed());
        System.out.println("Stock updated successfully Msg Is  Displayed As Expected");
        normalwait(5000);
        screenShot();
		
		
	}

	
	
	
}
