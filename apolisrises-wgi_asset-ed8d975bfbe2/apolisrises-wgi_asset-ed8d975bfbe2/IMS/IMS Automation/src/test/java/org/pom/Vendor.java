package org.pom;

import org.baseclass.Baseclass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

public class Vendor extends Baseclass {

	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='IMS ']")
	public WebElement IMSDrpDwn;
	
	@FindBy(xpath = "(//a[text()='Vendor'])[2]")
	public WebElement Vendor;
	
	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement Add_Vendor;
	
	
	@FindBy(xpath = "//input[@placeholder=' Vendor ']")
	public WebElement Vendor_Name;
	
	@FindBy(xpath = "//input[@placeholder='Vendor Code']")
	public WebElement Vendor_Code;
	
	@FindBy(xpath = "//input[@placeholder='Contact Person']")
	public WebElement Contact_Person;
	
	@FindBy(xpath = "//input[@placeholder='Email']")
	public WebElement Email;
	
	@FindBy(xpath = "//input[@placeholder='Phone Number']")
	public WebElement Phone_Number;
	
	@FindBy(xpath = "//input[@placeholder='Address 1']")
	public WebElement Address1;
	
	@FindBy(xpath = "//input[@placeholder='Address 2']")
	public WebElement Address2;
	
	@FindBy(xpath = "//input[@placeholder='City']")
	public WebElement City;
	
	@FindBy(xpath = "//input[@placeholder='State']")
	public WebElement State;
	
	@FindBy(xpath = "//input[@placeholder='Postal Code']")
	public WebElement Postal_Code;
	

	@FindBy(xpath = "//input[@placeholder='PAN No']")
	public WebElement Pan_No;
	
	@FindBy(xpath = "//input[@placeholder='VAT No']")
	public WebElement Vat_No;
	
	@FindBy(xpath = "//input[@placeholder='Fax']")
	public WebElement Fax;
	
	@FindBy(xpath = "//input[@placeholder='Description']")
	public WebElement Description;
	
	
	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement status;
	
	
	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement SubmitButton;
	
	@FindBy(xpath = "//div[@aria-label='Vendor added successfully']")
	public WebElement Vendor_Added_SuccessMsg;
	
	@FindBy(xpath = "//input[@placeholder='Ex. Vendor']")
	public WebElement Search_box;
	
	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;
	
	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;
	
	@FindBy(xpath = "(//span[text()='Inactive'])[1]")
	public WebElement Inactive;
	
	@FindBy(xpath = "//div[@aria-label='Vendor updated successfully']")
	public WebElement Vendor_updated_SuccessMsg;
	
	
	
	
	WebDriverWait wait = new WebDriverWait(driver, 10);

          public Vendor(WebDriver driver)  {
		
        	  
        	  this.driver = driver;
      		PageFactory.initElements(driver, this); 
        	  
	       }

		public void navigate_to_vendor_page() throws Exception {
			
			  elementClick(IMSDrpDwn);
	      		elementClick(Vendor);
		}

		public void click_on_add_button() throws Exception {
			
			normalwait(5000);
			elementClick(Add_Vendor);
			
		}

		public void enter_the_mandatory_fields_vendor_page() throws Exception {
		
			elementSendKeys(Vendor_Name, "w3schol");
			elementSendKeys(Vendor_Code, "12345");
			elementSendKeys(Contact_Person, "lahari");
			normalwait(3000);
			elementSendKeys(Email, "srs13@gmail.com");
			elementSendKeys(Phone_Number, "9876443216");
			elementSendKeys(Address1, "omr");
			elementSendKeys(Address2, "karappakam");
			normalwait(3000);
			elementSendKeys(City, "chennai");
			elementSendKeys(State, "tamilnadu");
			elementSendKeys(Postal_Code, "600019");
			normalwait(3000);
			elementSendKeys(Pan_No, "CHTxxxxx15H");
			elementSendKeys(Vat_No, "20xxxxxx258");
			elementSendKeys(Fax, "60");
			elementSendKeys(Description, "Nil");
			normalwait(3000);
			Select_DrpDwn(status, "Active");
			
		}

		public void submit_button_vendor_page() throws Exception {
			
			normalwait(5000);
			elementClick(SubmitButton);
			
		}

		public void vendor_added_successfully_message() throws Exception {
			
			
			wait.until(ExpectedConditions.visibilityOf(Vendor_Added_SuccessMsg));
			Assert.assertTrue(Vendor_Added_SuccessMsg.isDisplayed());
			System.out.println(" Vendor Added successfully Msg Is  Displayed As Expected");
			normalwait(5000);
			screenShot();
		}

		public void search_the_vendor() throws Exception {
			
			normalwait(5000);
			elementSendKeys(Search_box, "w3schol");
			
		}

		public void edit_option_vendor_page() throws Exception {
			
			elementClick(select_DrpDwn);
			elementClick(edit_DrpDwn);
			
		}

		public void edit_the_fields_vendor_page() throws Exception {
			
			normalwait(3000);
			Select_DrpDwn(status, "Inactive");
			
		}

		public void click_on_submit_button_vendor_page() throws Exception {
			
			normalwait(3000);
			elementClick(SubmitButton);
			
		}

		public void vendors_updated_successfully_message() throws Exception {
			

			wait.until(ExpectedConditions.visibilityOf(Vendor_updated_SuccessMsg));
			Assert.assertTrue(Vendor_updated_SuccessMsg.isDisplayed());
			System.out.println("Vendor Updated successfully Msg Is  Displayed As Expected");
			normalwait(3000);
			screenShot();
		}
          
          

}
