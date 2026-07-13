package org.pom;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.baseclass.Baseclass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

public class Productitem extends Baseclass {

	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='IMS ']")
	public WebElement IMSDrpDwn;

	@FindBy(xpath = "(//a[text()='Product Item'])[2]")
	public WebElement Productitem;

	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement Add_Productitem;

	
	@FindBy(xpath = "//mat-select[@formcontrolname='category_id']")
	public WebElement Category_DrpDwn;

	@FindBy(xpath = "//mat-select[@formcontrolname='subcategory_id']")
	public WebElement Subcategory_DrpDwn;

	// @FindBy(xpath = "//span[text()='Sub Category ']")
	// public WebElement Subcategory_DrpDwnname;

	@FindBy(xpath = "//input[@placeholder='Product Item']")
	public WebElement Productitem_name;

	@FindBy(xpath = "//input[@placeholder='Item Code']")
	public WebElement Item_Code;

	@FindBy(xpath = "//input[@placeholder='Description']")
	public WebElement Description;

	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement status;

	// @FindBy(xpath = "//span[text()='Submit']")
	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement SubmitButton;

	@FindBy(xpath = "//div[@aria-label='Product Item added successfully']")
	public WebElement Product_Item_Added_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex.Product Item']")
	public WebElement Search_box;

	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;

	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;

	@FindBy(xpath = "(//span[text()='Inactive'])[1]")
	public WebElement Inactive;

	@FindBy(xpath = "//div[@aria-label='Product Item updated successfully']")
	public WebElement Product_Item_updated_SuccessMsg;

	@FindBy(xpath = "//span[contains(text(),'Filter')]")
	public WebElement Filter_Btn;

	@FindBy(xpath = "//mat-label[text()='Category ']/../../..//mat-select//div//div//div")
	public WebElement Filter_Category_DrpDwn;

	@FindBy(xpath = "//mat-label[text()='Sub Category ']/../../..//mat-select//div//div//div")
	public WebElement Filter_Subcategory_DrpDwn;

	@FindBy(xpath = "//span[text()='Clear Filter']")
	public WebElement Clear_btn;

	@FindBy(xpath = "//span[text()='Import ']")
	public WebElement Import;

	@FindBy(xpath = "/html/body/app-root/app-layout-main/mat-sidenav-container/mat-sidenav-content/main/app-productlist-add-import/form/div/div/div/mat-card/mat-card-content/div/div[2]/div/p/input")
	public WebElement Uploadfile;

	@FindBy(xpath = "//span[text()='Submit']")
	public WebElement Submit;

	@FindBy(xpath = "//div[@aria-label='Product Item imported successfully']")
	public WebElement Product_Item_imported_Successfullymsg;

	@FindBy(xpath = "//span[text()=' Download File Reference']")
	public WebElement Download_file_reference;

	@FindBy(xpath = "//span[text()='Cancel']")
	public WebElement Cancel;

	@FindBy(xpath = "//span[text()='Export ']")
	public WebElement Export;

	WebDriverWait wait = new WebDriverWait(driver, 10);

	public Productitem(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void navigate_to_Productitem() throws Exception {

		elementClick(IMSDrpDwn);
		elementClick(Productitem);

	}

	public void click_on_add_button() throws Exception {

		normalwait(5000);
		elementClick(Add_Productitem);

	}

	public void enter_the_mandatory_fields_Productitem_page() throws Exception {

		normalwait(3000);
		Select_DrpDwn(Category_DrpDwn, "General");

		Select_DrpDwn(Subcategory_DrpDwn, "Uniform");

		elementSendKeys(Productitem_name, "Yogisas");
		normalwait(3000);
		elementSendKeys(Item_Code, "402");

		elementSendKeys(Description, "Nil");
		normalwait(3000);
		Select_DrpDwn(status, "Active");
		
	}

	public void submit_button_Productitem_page() throws Exception {

		normalwait(5000);
		elementClick(SubmitButton);

	}

	public void Productitem_added_successfully_message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(Product_Item_Added_SuccessMsg));
		Assert.assertTrue(Product_Item_Added_SuccessMsg.isDisplayed());
		System.out.println(" Product_Item Added successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		  screenShot();

	}

	public void search_the_Productitem() throws Exception {

		normalwait(5000);
		elementSendKeys(Search_box, "Yogisas");

	}

	public void edit_option_Productitem_page() throws Exception {

		elementClick(select_DrpDwn);
		elementClick(edit_DrpDwn);
	}

	public void edit_the_fields_Productitem_page() throws Exception {

		normalwait(3000);
		Select_DrpDwn(status, "Inactive");

	}

	public void click_on_submit_button_Productitem_page() throws Exception {

		normalwait(3000);
		elementClick(SubmitButton);

	}

	public void Productitem_updated_successfully_message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(Product_Item_updated_SuccessMsg));
		Assert.assertTrue(Product_Item_updated_SuccessMsg.isDisplayed());
		System.out.println("Product_Item Updated successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		  screenShot();

	}

	public void click_on_filter_button() throws Exception {

		normalwait(3000);
		elementClick(Filter_Btn);
	}

	public void give_the_required_details() throws Exception {

		normalwait(3000);
		Select_DrpDwn(Filter_Category_DrpDwn, "Food");
		Select_DrpDwn(Filter_Subcategory_DrpDwn, "beverage");

	}

	public void click_on_clear_filter() throws Exception {

		normalwait(3000);
		actionClickElement(Clear_btn);
		Robot rob = new Robot();
		rob.keyPress(KeyEvent.VK_ESCAPE);
		rob.keyRelease(KeyEvent.VK_ESCAPE);

	}

	public void click_on_import() throws Exception {

		normalwait(3000);
		elementClick(Import);

	}

	public void Uploadfile(String Filename, String FilePath) throws Exception {


		jsElementClick(
				"/html/body/app-root/app-layout-main/mat-sidenav-container/mat-sidenav-content/main/app-productlist-add-import/form/div/div/div/mat-card/mat-card-content/div/div[2]/div/p/input");

		normalwait(2000);
		String fp = FilePath + Filename;
		StringSelection sel = new StringSelection(fp);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(sel, null);
		Robot rob = new Robot();
		rob.keyPress(KeyEvent.VK_CONTROL);
		rob.keyPress(KeyEvent.VK_V);
		rob.keyRelease(KeyEvent.VK_V);
		rob.keyRelease(KeyEvent.VK_CONTROL);
		normalwait(1000);
		rob.keyPress(KeyEvent.VK_ENTER);
		rob.keyRelease(KeyEvent.VK_ENTER);
		normalwait(1000);
		
		elementClick(Submit);
		
		
	}
	
	public void Product_Item_imported_success_message() throws Exception {
		
		wait.until(ExpectedConditions.visibilityOf(Product_Item_imported_Successfullymsg));
		Assert.assertTrue(Product_Item_imported_Successfullymsg.isDisplayed());
		System.out.println("Product_Item imported successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		
		elementClick(Download_file_reference);
		
		normalwait(5000);
		elementClick(Cancel);
		  screenShot();
		
	}

	
	


	public void click_on_export() throws Exception {

		normalwait(3000);
		elementClick(Export);

	}
	

	
	

}
