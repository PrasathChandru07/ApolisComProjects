package org.pom;

import org.baseclass.Baseclass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

public class Casepack extends Baseclass {
	
	

	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='IMS ']")
	public WebElement IMSDrpDwn;
	
	@FindBy(xpath = "(//a[text()='Case Pack'])[2]")
	public WebElement Casepack;
	
	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement AddCasepack;
	
	@FindBy(xpath = "//input[@placeholder='Case Pack']")
	public WebElement Casepack_Name;
	
	@FindBy(xpath = "//input[@placeholder='Description']")
	public WebElement description;

	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement status;
	
	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement Submit_btn;

	@FindBy(xpath = "//div[@aria-label='Case Pack added successfully']")
	public WebElement Casepack_Added_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex.Case Pack']")
	public WebElement Search_box;

	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;

	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;

	@FindBy(xpath = "//div[@aria-label='Case Pack updated successfully']")
	public WebElement Casepack_Updated_SuccessMsg;

	WebDriverWait wait = new WebDriverWait(driver, 10);
	
	public Casepack(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}

	public void navigate_to_Casepack() throws Exception {
		
	    normalwait(3000);
		
			elementClick(IMSDrpDwn);
			elementClick(Casepack);
		
	}

	public void add_button_in_Casepack_page() throws Exception {
		
		normalwait(3000);
		elementClick(AddCasepack);
	}

	public void fill_mandatory_fields_in_casepack_page() throws Exception {
		
		normalwait(3000);
		elementSendKeys(Casepack_Name, "amazon40");
		normalwait(3000);
		elementSendKeys(description, "amz");
		Select_DrpDwn(status, "Active");
		
	}

	public void click_on_submit_button() throws Exception {
		
		normalwait(5000);
		elementClick(Submit_btn);
		
	}

	public void Casepack_added_successfully_message() throws Exception {
		
		wait.until(ExpectedConditions.visibilityOf(Casepack_Added_SuccessMsg));
		Assert.assertTrue(Casepack_Added_SuccessMsg.isDisplayed());
		System.out.println("Casepack added successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();
		
	}

	public void user_search_the_Casepack() throws Exception {
		normalwait(5000);
		elementSendKeys(Search_box, "amazon40");
		
	}

	public void click_on_edit_option() throws Exception {
	
		elementClick(select_DrpDwn);
		elementClick(edit_DrpDwn);
		
	}

	public void edit_the_fields_in_Casepack_page() throws Exception {
		
		normalwait(3000);
		Select_DrpDwn(status, "Inactive");
		
	}

	public void click_submit_button() throws Exception {
		normalwait(5000);
		elementClick(Submit_btn);
		
	}

	public void casepack_updated_successfully_message() throws Exception {
		
		wait.until(ExpectedConditions.visibilityOf(Casepack_Updated_SuccessMsg));
		Assert.assertTrue(Casepack_Updated_SuccessMsg.isDisplayed());
		System.out.println("casepack updated successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();
		
	}

}
