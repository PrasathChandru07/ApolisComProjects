package org.pom;

import org.baseclass.Baseclass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

public class GLCode extends Baseclass {
	

	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='IMS ']")
	public WebElement IMSDrpDwn;
	
	@FindBy(xpath = "//a[text()='Gl Code']")
	public WebElement Glcode;
	
	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement addGlcode;
	
	@FindBy(xpath = "//input[@placeholder='GL Code Name']")
	public WebElement Glcode_Name;
	
	@FindBy(xpath = "//input[@placeholder='GL Code ']")
	public WebElement Glcode_text;
	
	@FindBy(xpath = "//input[@placeholder='Description']")
	public WebElement description;

	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement status;

	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement Submit;

	@FindBy(xpath = "//div[@aria-label='GL Code added successfully']")
	public WebElement GLCode_Added_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex.GL Code']")
	public WebElement Search_box;

	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;

	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;

	@FindBy(xpath = "//div[@aria-label='GL Code updated successfully']")
	public WebElement GLCode_Updated_SuccessMsg;
	
	WebDriverWait wait = new WebDriverWait(driver, 10);
	
        public GLCode(WebDriver driver) {
		
        	this.driver = driver;
    		PageFactory.initElements(driver, this);	
        	
	  }

		public void navigate_to_Glcode() throws Exception {
			
		
			normalwait(3000);
			elementClick(IMSDrpDwn);
			elementClick(Glcode);
			
			
		}

		public void click_Add_Btn() throws Exception {
			
			normalwait(3000);
			elementClick(addGlcode);
			
		}

		public void enter_Mandatory_Fields() throws Exception {
			
			normalwait(3000);
			elementSendKeys(Glcode_Name, "Beverage63");
			normalwait(3000);
			elementSendKeys(Glcode_text, "50124");
			normalwait(3000);
			elementSendKeys(description, "test");
			normalwait(3000);
			Select_DrpDwn(status, "Active");
			
		}

		public void submit_Button() throws Exception {
			
			normalwait(5000);
			elementClick(Submit);
			
		}

		public void glcode_Added_Successfully_Message() throws Exception {
			
			wait.until(ExpectedConditions.visibilityOf(GLCode_Added_SuccessMsg));
			Assert.assertTrue(GLCode_Added_SuccessMsg.isDisplayed());
			System.out.println("GLCode added  successfully Msg Is  Displayed As Expected");
			normalwait(5000);
			screenShot();
			
		}

		public void search_the_Glcode() throws Exception {
			
			elementSendKeys(Search_box, "Beverage63");
			
		}

		public void edit_Option() throws Exception {
			
			elementClick(select_DrpDwn);
			elementClick(edit_DrpDwn);
			
		}

		public void edit_All_The_Fields() throws Exception {
			
			normalwait(3000);
			elementSendKeys(Glcode_Name, "test1");
			normalwait(3000);
			elementClear(description);
			elementSendKeys(description, "ram");
			normalwait(3000);
			Select_DrpDwn(status, "Inactive");
			
		}

		public void submit_Btn() throws Exception {
			normalwait(3000);
			elementClick(Submit);
			
		}

		public void Glcode_Updated_Successfully_Message() throws Exception {
		
			wait.until(ExpectedConditions.visibilityOf(GLCode_Updated_SuccessMsg));
			Assert.assertTrue(GLCode_Updated_SuccessMsg.isDisplayed());
			System.out.println("Glcode Updated successfully Msg Is  Displayed As Expected");
			normalwait(5000);
			screenShot();
			
		}
		
		
		
		
	
	
}
