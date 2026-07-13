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

public class Subcategory extends Baseclass{
	



	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='IMS ']")
	public WebElement IMSDrpDwn;
	
	@FindBy(xpath = "(//a[text()='Sub Category'])[2]")
	public WebElement Sub_Category;
	
	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement Add_SubCategory;
	
	//@FindBy(xpath = "//mat-label[text()=' Category ']/../../..//mat-select//div//div//div")
	@FindBy(xpath = "//mat-select[@formcontrolname='category_id']")
	public WebElement Category_DrpDwn;
	
	@FindBy(xpath = "//span[text()='Food']")
	public WebElement Category_DrpDwnname;
	
	@FindBy(xpath = "//input[@placeholder='Sub Category']")
	public WebElement Subcategory;
	

	@FindBy(xpath = "//input[@placeholder='Description']")
	public WebElement Description;
	
	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement status;
	
	//@FindBy(xpath = "//span[text()='Submit']")
	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement SubmitButton;
	
	@FindBy(xpath = "//div[@aria-label='Sub Category added successfully']")
	public WebElement Sub_Category_Added_SuccessMsg;
	
	@FindBy(xpath = "//input[@placeholder='Ex.Sub Category']")
	public WebElement Search_box;
	
	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;
	
	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;
	
	@FindBy(xpath = "(//span[text()='Inactive'])[1]")
	public WebElement Inactive;
	
	@FindBy(xpath = "//div[@aria-label='Sub Category updated successfully']")
	public WebElement sub_category_updated_SuccessMsg;
	
	@FindBy(xpath = "//span[contains(text(),'Filter')]")
	public WebElement Filter_Btn;
	
	 @FindBy(xpath = "//mat-label[text()='Category ']/../../..//mat-select//div//div//div")
	 public WebElement filter_DrpDwn;
	
	@FindBy(xpath = "//span[text()='Clear Filter']")
	public WebElement Clear_btn;
	
	
	WebDriverWait wait = new WebDriverWait(driver, 10);

	public Subcategory(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void navigate_to_subcategory() throws Exception {
		
		normalwait(3000);
		elementClick(IMSDrpDwn);
		normalwait(3000);
		elementClick(Sub_Category);
		
	}

	public void Add_SubCategory() throws Exception {
		
		
		normalwait(5000);
		elementClick(Add_SubCategory);
	}

	public void give_the_mandatory_fields() throws Exception {
		
		normalwait(3000);
		Select_DrpDwn(Category_DrpDwn, "Food");
		normalwait(3000);
		elementSendKeys(Subcategory, "tea");
		normalwait(3000);
		elementSendKeys(Description, "soups");
		normalwait(3000);
		Select_DrpDwn(status, "Active");
		
	}

	public void click_on_submit_button() throws Exception {
		normalwait(5000);
		elementClick(SubmitButton);
	
	}


	public void Sub_category_added_successfully_message() {
		wait.until(ExpectedConditions.visibilityOf(Sub_Category_Added_SuccessMsg));
		Assert.assertTrue(Sub_Category_Added_SuccessMsg.isDisplayed());
		System.out.println("Sub Category added successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		
	}

	public void search_the_sub_category() throws Exception {
		
		normalwait(5000);
		elementSendKeys(Search_box, "Food");
		
	}


	public void click_on_edit_option_in_sub_category() throws Exception {
		
		elementClick(select_DrpDwn);
		elementClick(edit_DrpDwn);
	}

	public void edit_the_fields_in_sub_category() throws Exception {
		
		normalwait(3000);
		Select_DrpDwn(status, "Inactive");
		
//		elementClick(status);
//		elementClick(Inactive);
		
	}

	public void submit_button_in_sub_category_page() throws Exception {
		normalwait(3000);
		elementClick(SubmitButton);
		
	}

	public void sub_category_updated_successfully_message() {
		wait.until(ExpectedConditions.visibilityOf(sub_category_updated_SuccessMsg));
		Assert.assertTrue(sub_category_updated_SuccessMsg.isDisplayed());
		System.out.println(" service_map Updated successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		
	}


	public void click_on_filter_button() throws Exception {
		
		normalwait(2000);
		elementClick(Filter_Btn);
		
	}

	public void give_the_required_details_in_sub_category() throws Exception {
		
		normalwait(3000);
		Select_DrpDwn(filter_DrpDwn, "Food ");
		normalwait(3000);
		
	}

	public void clear_filter_in_sub_category() throws Exception {
		
		normalwait(3000);
		actionClickElement(Clear_btn);
		Robot rob = new Robot();
        rob.keyPress(KeyEvent.VK_ESCAPE);
        rob.keyRelease(KeyEvent.VK_ESCAPE); 
		
	}

}
