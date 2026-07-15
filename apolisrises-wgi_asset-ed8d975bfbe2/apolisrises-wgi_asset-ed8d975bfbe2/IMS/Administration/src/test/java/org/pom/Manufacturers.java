package org.pom;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

public class Manufacturers extends BaseClass {
	
	
	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='Administration']")
	public WebElement AdministrationDrpDwn;

	@FindBy(xpath = "(//a[text()='Manufacturers'])[2]")
	public WebElement Manufacturers;

	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement Add_btn;

	@FindBy(xpath = "//mat-label[text()='Property ']/../../..//mat-select//div//div//div")
	public WebElement Property_DrpDwn;
	
	@FindBy(xpath = "//input[@placeholder='Manufacture Name']")
	public WebElement Manufacture_Name;
	
	@FindBy(xpath = "//input[@placeholder='Registration Code']")
	public WebElement Registration_Code;
	
	@FindBy(xpath = "//input[@placeholder='Contact Person']")
	public WebElement Contact_Person;
	
	@FindBy(xpath = "//input[@placeholder='Email']")
    public WebElement Email;
	
	@FindBy(xpath = "//input[@placeholder='Phone Number']")
    public WebElement Phone_Number;
	
	@FindBy(xpath = "//input[@placeholder='Address 1']")
	public WebElement Address1;
	
	@FindBy(xpath = "//input[@placeholder='Address2']")
	public WebElement Address2;
	
	@FindBy(xpath = "//input[@placeholder='City']")
    public WebElement City;
	
	@FindBy(xpath = "//input[@placeholder='State']")
    public WebElement State;
	
	@FindBy(xpath = "//input[@placeholder='Postal Code']")
	public WebElement Postal_Code;
	
	
	@FindBy(xpath = "//input[@placeholder='PAN No']")
	public WebElement PAN_No;
	
	@FindBy(xpath = "//input[@placeholder='VAT No']")
	public WebElement VAT_No;
	
	@FindBy(xpath = "//input[@placeholder='Fax']")
	public WebElement Fax;
	
	@FindBy(xpath = "//input[@placeholder='Description']")
	public WebElement Description;
	
	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
    public WebElement status;
	
	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement SubmitButton;
	
	
	 @FindBy(xpath = "//div[@aria-label='Manufacturer added successfully']")
	    public WebElement Manufacturer_Added_SuccessMsg;
	 
	 @FindBy(xpath = "//input[@placeholder='Ex. Manufacturer Name']")
	    public WebElement Search_box;
	 
	 @FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	    public WebElement select_DrpDwn;

	    @FindBy(xpath = "//mat-icon[text()='edit']")
	    public WebElement edit_DrpDwn;
	    
	    
	    @FindBy(xpath = "//div[@aria-label='Manufacturer updated successfully']")
		public WebElement Manufacturer_updated_SuccessMsg;

		@FindBy(xpath = "//span[contains(text(),'Filter')]")
		public WebElement Filter_Btn;

		@FindBy(xpath = "//span[text()='Clear Filter']")
		public WebElement Clear_btn;
	
	
	
	
	

	WebDriverWait wait = new WebDriverWait(driver, 10);

	public Manufacturers(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void navigate_to_manufacturers() throws Exception {
		normalwait(3000);
		elementClick(AdministrationDrpDwn);
		elementClick(Manufacturers);
	}

	public void click_on_add_btn() throws Exception {
		normalwait(3000);
		
		elementClick(Add_btn);
	}

	public void enter_the_mandatory_fields_manufacturers_page() throws Exception {

		normalwait(3000);
		Select_DrpDwn(Property_DrpDwn, "COURTYARD EDGEWATER NYC AREA");
		
		elementSendKeys(Manufacture_Name, "kallis");
		elementSendKeys(Registration_Code, "102");
		elementSendKeys(Contact_Person, "raki");
        normalwait(3000);
		elementSendKeys(Email, "raki3@gmail.com");
		elementSendKeys(Phone_Number, "6185998411");
		elementSendKeys(Address1, "kanigiri");
		elementSendKeys(Address2, "ongole");
        normalwait(3000);
		elementSendKeys( City, "hyderabad");
		elementSendKeys(State, "telangana");
		elementSendKeys(Postal_Code, "500073");
		elementSendKeys(PAN_No, "BHPUC3537T");
        normalwait(3000);
		elementSendKeys(VAT_No, "203");
		elementSendKeys(Fax, "123");
		elementSendKeys(Description, "krg");
		Select_DrpDwn(status, "Active");
	
		
	}

	public void submit_button() throws Exception {
		
		   normalwait(5000);
	        elementClick(SubmitButton);	
	}
	
	
	 public void manufacturers_Added_Successfully_Message() throws Exception {

	        wait.until(ExpectedConditions.visibilityOf(Manufacturer_Added_SuccessMsg));
	        Assert.assertTrue(Manufacturer_Added_SuccessMsg.isDisplayed());
	        System.out.println("Manufacturers Added successfully Msg Is  Displayed As Expected");
	        normalwait(5000);
	        screenShot();
	    }
	 

	public void Search_the_manufacturers() throws Exception {
		
		  normalwait(5000);
	        elementSendKeys(Search_box, "kallis");
	}

	public void edit_option() throws Exception {
		
		 elementClick(select_DrpDwn);
	        elementClick(edit_DrpDwn);
	
		
	}

	public void edit_the_fields() throws Exception {
		normalwait(5000);

	             Select_DrpDwn(status, "Inactive");
		
		
	}

	

	public void submit_btn() throws Exception {
		
		   normalwait(5000);
	        elementClick(SubmitButton);	
	}
	
	
	public void Manufacturer_Updated_SuccessMsg() throws Exception {
		
		 wait.until(ExpectedConditions.visibilityOf(Manufacturer_updated_SuccessMsg));
	        Assert.assertTrue(Manufacturer_updated_SuccessMsg.isDisplayed());
	        System.out.println("Manufacturer Updated successfully Msg Is  Displayed As Expected");
	        normalwait(5000);
	        screenShot();
	}

	
	public void filter_button_manufacturers_page() throws Exception {

		normalwait(3000);
		elementClick(Filter_Btn);
	}

	public void give_the_required_details_manufacturers_page() throws Exception {

		normalwait(3000);
		Select_DrpDwn(Property_DrpDwn, "HILTON FORT WAYNE");

	}

	public void click_on_clear_filter_manufacturers_page() throws Exception {

		normalwait(3000);
		actionClickElement(Clear_btn);
		Robot rob = new Robot();
        rob.keyPress(KeyEvent.VK_ESCAPE);
        rob.keyRelease(KeyEvent.VK_ESCAPE); 
        
        closeBrowser();
	}
	

}
