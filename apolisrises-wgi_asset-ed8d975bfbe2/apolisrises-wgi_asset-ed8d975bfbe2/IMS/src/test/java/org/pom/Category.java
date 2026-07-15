package org.pom;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.baseclass.Baseclass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

public class Category extends Baseclass {
	
	
	

	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='IMS ']")
	public WebElement IMSDrpDwn;
	
	@FindBy(xpath = "(//a[text()='Category'])[2]")
	public WebElement Category;
	
	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement AddCategory;
	
	
	@FindBy(xpath = "//input[@placeholder='Category']")
	public WebElement Categorytxt;

	
	@FindBy(xpath = "//input[@placeholder='Description']")
	public WebElement Description;
	
	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement status;
	
	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement SubmitButton;
	
	@FindBy(xpath = "//div[@aria-label='Category added successfully']")
	public WebElement Category_Added_SuccessMsg;
	
	@FindBy(xpath = "//input[@placeholder='Ex.Category']")
	public WebElement Search_Box;
	
	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;
	
	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;
	
	@FindBy(xpath = "//div[@aria-label='Category updated successfully']")
	public WebElement Category_Updated_SuccessMsg;
	
	
	WebDriverWait wait = new WebDriverWait(driver, 10);


	public Category(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void navigate_to_ImsCategory() throws Exception {
		normalwait(3000);
		elementClick(IMSDrpDwn);
		normalwait(3000);
		elementClick(Category);
		
		
	}
	
	public void Add_Category() throws Exception {


		normalwait(3000);
		elementClick(AddCategory);
		elementSendKeys(Categorytxt, "drinks");
		normalwait(3000);
//		elementClick(Description);
		elementSendKeys(Description, "liquid");
		normalwait(2000);
		Select_DrpDwn(status, "Active");
		elementClick(SubmitButton);
	}
	
	public void verify_addcategory_successmsg() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(Category_Added_SuccessMsg));
		Assert.assertTrue(Category_Added_SuccessMsg.isDisplayed());
		System.out.println("Category added successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();

	}

	public void search_Add_Category() throws Exception {
		
		elementSendKeys(Search_Box, "drinks");
		
	}

	public void edit_Option() throws Exception {
		elementClick(select_DrpDwn);
		elementClick(edit_DrpDwn);
		
	}

	public void edit_the_fields() throws Exception {
		normalwait(3000);
		Select_DrpDwn(status, "Inactive");
		
	}

	public void submit_Btn() throws Exception {
		normalwait(5000);
		elementClick(SubmitButton);
		
	}

	public void updated_Successfully_Message() {
	
		wait.until(ExpectedConditions.visibilityOf(Category_Updated_SuccessMsg));
		Assert.assertTrue(Category_Updated_SuccessMsg.isDisplayed());
		System.out.println("Category updated  successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		
	}
	
	


}
