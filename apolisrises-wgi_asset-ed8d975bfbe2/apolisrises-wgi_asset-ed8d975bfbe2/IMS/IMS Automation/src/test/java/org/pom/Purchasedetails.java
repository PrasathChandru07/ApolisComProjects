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

public class Purchasedetails extends Baseclass {

	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='IMS ']")
	public WebElement IMSDrpDwn;

	@FindBy(xpath = "(//a[text()='Purchase Details'])[2]")
	public WebElement Purchasedetails;

	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement Add_Purchasedetails;

	@FindBy(xpath = "//mat-select[@formcontrolname='properties_id']")
	public WebElement Properties_DrpDwn;

	@FindBy(xpath = "//input[@formcontrolname='product_item_id']")
	public WebElement Productitem_id;

	@FindBy(xpath = "//input[@formcontrolname='product_item_code']")
	public WebElement Productitem_code;

	@FindBy(xpath = "//input[@formcontrolname='category_id']")
	public WebElement category_id;

	@FindBy(xpath = "//input[@formcontrolname='subcategory_id']")
	public WebElement subcategory_id;

	@FindBy(xpath = "//mat-select[@formcontrolname='vendor_id']")
	public WebElement vendor_id;

	@FindBy(xpath = "//mat-select[@formcontrolname='department_id']")
	public WebElement department_id;

	@FindBy(xpath = "//mat-select[@formcontrolname='store_id']")
	public WebElement store_id;

	@FindBy(xpath = "//mat-select[@formcontrolname='glcode_id']")
	public WebElement glcode_id;

	@FindBy(xpath = "//mat-select[@formcontrolname='casepack_id']")
	public WebElement casepack_id;

	@FindBy(xpath = "//mat-select[@formcontrolname='manufacturer_id']")
	public WebElement manufacturer_id;

	@FindBy(xpath = "//input[@formcontrolname='location']")
	public WebElement location;

	@FindBy(xpath = "//input[@formcontrolname='quantity']")
	public WebElement quantity;

	@FindBy(xpath = "//input[@formcontrolname='product_price']")
	public WebElement product_price;

	@FindBy(xpath = "//input[@formcontrolname='invoice_number']")
	public WebElement invoice_number;

	@FindBy(xpath = "//input[@formcontrolname='invoice_date']")
	public WebElement invoice_date;

	@FindBy(xpath = "//input[@formcontrolname='purchase_date']")
	public WebElement purchase_date;

	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement Status;

//	@FindBy(xpath = "//span[text()='Active']")
//	public WebElement status;

	// @FindBy(xpath = "//span[text()='Submit']")
	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement SubmitButton;

	@FindBy(xpath = "//div[@aria-label='Purchase details added successfully']")
	public WebElement Purchase_details_added_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex.Purchase Details ']")
	public WebElement Search_box;

	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;

	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;

	@FindBy(xpath = "(//span[text()='Inactive'])[1]")
	public WebElement Inactive;

	@FindBy(xpath = "//div[@aria-label='Purchase details updated successfully']")
	public WebElement Purchase_details_updated_SuccessMsg;

	@FindBy(xpath = "//span[contains(text(),'Filter')]")
	public WebElement Filter_Btn;

	@FindBy(xpath = "//mat-label[text()='Property ']/../../..//mat-select//div//div//div")
	public WebElement Filter_Property_DrpDwn;

	@FindBy(xpath = "//mat-label[text()='Category ']/../../..//mat-select//div//div//div")
	public WebElement Filter_Category_DrpDwn;

	@FindBy(xpath = "//mat-label[text()='Sub Category ']/../../..//mat-select//div//div//div")
	public WebElement Filter_Subcategory_DrpDwn;

	@FindBy(xpath = "//input[@id='mat-input-40']")
	public WebElement Filter_FromDate_DrpDwn;

	@FindBy(xpath = "//input[@id='mat-input-41']")
	public WebElement Filter_ToDate_DrpDwn;

	@FindBy(xpath = "//span[text()='Clear Filter']")
	public WebElement Clear_btn;

	@FindBy(xpath = "//span[text()='Import ']")
	public WebElement Import;

	@FindBy(xpath = "/html/body/app-root/app-layout-main/mat-sidenav-container/mat-sidenav-content/main/app-productlist-add-import/form/div/div/div/mat-card/mat-card-content/div/div[2]/div/p/input")
	public WebElement Uploadfile;

	@FindBy(xpath = "//span[text()='Submit']")
	public WebElement Submit;

	@FindBy(xpath = "//div[@aria-label='Purchase details imported successfully']")
	public WebElement Purchase_details_imported_Successfullymsg;

	@FindBy(xpath = "//span[text()=' Download File Reference']")
	public WebElement Download_file_reference;

	@FindBy(xpath = "//span[text()='Cancel']")
	public WebElement Cancel;

	@FindBy(xpath = "//span[text()='Export ']")
	public WebElement Export;

	WebDriverWait wait = new WebDriverWait(driver, 10);

	public Purchasedetails(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void navigate_to_Purchasedetails() throws Exception {

		elementClick(IMSDrpDwn);
		elementClick(Purchasedetails);

	}

	public void click_on_add_button() throws Exception {

		normalwait(5000);
		elementClick(Add_Purchasedetails);

	}

	public void enter_the_mandatory_fields_Purchasedetails_page() throws Exception {

		normalwait(3000);
		Select_DrpDwn(Properties_DrpDwn, "RESIDENCE INN");

		Select_DrpDwn(Productitem_id, "science");


		Select_DrpDwn(vendor_id, "BECKMEN VINEYARDS");

		Select_DrpDwn(department_id, "AC Beverage");
		Select_DrpDwn(store_id, "Gift Shop");
		Select_DrpDwn(glcode_id, "Beverage");

		Select_DrpDwn(casepack_id, "1/400 CT");

		Select_DrpDwn(manufacturer_id, "AAF INTERNATIONAL");
		elementSendKeys(location, "chennai");

		elementSendKeys(quantity, "1");
		elementSendKeys(product_price, "3");
		elementSendKeys(invoice_number, "123456");
		doubleClickElement(invoice_date);
		elementSendKeys(invoice_date, "08-08-2022");
		doubleClickElement(purchase_date);
		elementSendKeys(purchase_date, "08-15-2022");

		normalwait(3000);
		Select_DrpDwn(Status, "Inactive");

	}

	public void submit_button_Purchasedetails_page() throws Exception {

		normalwait(3000);
		elementClick(SubmitButton);

	}

	public void Purchasedetails_added_successfully_message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(Purchase_details_added_SuccessMsg));
		Assert.assertTrue(Purchase_details_added_SuccessMsg.isDisplayed());
		System.out.println("Purchase details added successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		  screenShot();
	}

	public void search_the_Purchasedetails() throws Exception {

		normalwait(5000);
		elementSendKeys(Search_box, "science");
	}

	public void edit_option_Purchasedetails_page() throws Exception {

		elementClick(select_DrpDwn);
		elementClick(edit_DrpDwn);
	}

	public void edit_the_fields_Purchasedetails_page() throws Exception {
		normalwait(3000);
		Select_DrpDwn(Status, "Active");

	}

	public void submit_button_Edited_Purchasedetails_page() throws Exception {

		normalwait(3000);
		elementClick(SubmitButton);

	}

	public void Purchasedetails_updated_successfully_message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(Purchase_details_updated_SuccessMsg));
		Assert.assertTrue(Purchase_details_updated_SuccessMsg.isDisplayed());
		System.out.println("Purchase details updated successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		  screenShot();

	}

	public void click_on_filter_button_in_Purchasedetails_page() throws Exception {
		normalwait(3000);
		elementClick(Filter_Btn);

	}

	public void give_the_required_details_in_purchasedetails_page() throws Exception {

		normalwait(3000);
		Select_DrpDwn(Filter_Property_DrpDwn, "AC HOTELS BY MARRIOTT");
		Select_DrpDwn(Filter_Category_DrpDwn, "Beverage");
		normalwait(3000);
		Select_DrpDwn(Filter_Subcategory_DrpDwn, "Vodka");
		
		doubleClickElement(Filter_FromDate_DrpDwn);
		elementSendKeys(Filter_FromDate_DrpDwn, "9/1/2022");
		normalwait(3000);
		doubleClickElement(Filter_ToDate_DrpDwn);
		elementSendKeys(Filter_ToDate_DrpDwn, "9/31/2022");

	}

	public void click_on_clear_filter_in_purchasedetails_page() throws Exception {
		normalwait(3000);
		actionClickElement(Clear_btn);
		Robot rob = new Robot();
		rob.keyPress(KeyEvent.VK_ESCAPE);
		rob.keyRelease(KeyEvent.VK_ESCAPE);

	}

	public void click_on_import_in_purchasedetails_page() throws Exception {
		normalwait(3000);
		elementClick(Import);

	}

	public void Uploadfile(String Filename, String FilePath) throws Exception {

		jsElementClick(
				"/html/body/app-root/app-layout-main/mat-sidenav-container/mat-sidenav-content/main/app-product-add-import/form/div/div/div/mat-card/mat-card-content/div/div[2]/div/p/input");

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

	public void Purchase_details__imported_success_message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(Purchase_details_imported_Successfullymsg));
		Assert.assertTrue(Purchase_details_imported_Successfullymsg.isDisplayed());
		System.out.println("Product_Item imported successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		  screenShot();

		elementClick(Download_file_reference);

		normalwait(5000);
		elementClick(Cancel);
	}

	public void click_on_export() throws Exception {
		normalwait(3000);
		elementClick(Export);

	}

}
