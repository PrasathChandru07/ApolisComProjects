package org.pom;

import org.baseclass.Baseclass;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

public class Department extends Baseclass{
	
	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='IMS ']")
	public WebElement IMSDrpDwn;
	
	@FindBy(xpath = "(//a[text()='Department'])[2]")
	public WebElement Department;
	
	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement AddDepartment;
	
	@FindBy(xpath = "//input[@placeholder='Department ']")
	public WebElement Departmenttxt;
	
	@FindBy(xpath = "//input[@formcontrolname='dept_code']")
	public WebElement Deptcode;
	
	@FindBy(xpath = "//input[@placeholder='Description']")
	public WebElement Description;
	
	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement status;
	
	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement SubmitButton;
	
	@FindBy(xpath = "//div[@aria-label='Department added successfully']")
	public WebElement Department_Added_SuccessMsg;
	
	@FindBy(xpath = "//input[@placeholder='Ex.Department']")
	public WebElement Search_Box;
	
	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;
	
	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;
	
	@FindBy(xpath = "//div[@aria-label='Department updated successfully']")
	public WebElement Department_Updated_SuccessMsg;
	
	WebDriverWait wait = new WebDriverWait(driver, 10);
	
	public Department(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void click_on_department() throws Exception {
		
		normalwait(3000);
		elementClick(IMSDrpDwn);
		normalwait(3000);
		elementClick(Department);
		
	}

	public void enters_to_department_page_click_on_add_button() throws Exception {
		
		normalwait(3000);
		elementClick(AddDepartment);
		
	}

	public void give_the_mandatory_fields() throws Exception {
		
		normalwait(3000);
		elementClick(Department);
		elementSendKeys(Departmenttxt, "degree22");
		elementSendKeys(Deptcode, "105");
		normalwait(3000);
		elementSendKeys(Description, "math");
		normalwait(2000);
		Select_DrpDwn(status, "Active");
		
		
	}

	public void click_on_submit_button() throws Exception {
		
		elementClick(SubmitButton);
		
	}

	public void department_added_successfully_message_is_displayed() throws Exception {
		
		wait.until(ExpectedConditions.visibilityOf(Department_Added_SuccessMsg));
		Assert.assertTrue(Department_Added_SuccessMsg.isDisplayed());
		System.out.println("Department added  successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();
		
		
	}

	public void search_the_department() throws Exception {
		
		elementSendKeys(Search_Box, "degree22");
		normalwait(5000);
		elementClick(select_DrpDwn);
		normalwait(5000);
		elementClick(edit_DrpDwn);
		normalwait(3000);
		Select_DrpDwn(status, "Inactive");
		normalwait(3000);
		elementClick(SubmitButton);
		
	}

	public void Department_updated_successfully_message_is_displayed() throws Exception  {
	
		wait.until(ExpectedConditions.visibilityOf(Department_Updated_SuccessMsg));
		Assert.assertTrue(Department_Updated_SuccessMsg.isDisplayed());
		System.out.println("Department updated  successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();
		
	}	
	
}


