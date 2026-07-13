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

public class ServiceMap extends BaseClass {

	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='Administration']")
	public WebElement AdministrationDrpDwn;

	@FindBy(xpath = "//a[text()=' Service Map']")
	public WebElement Service_Map;

	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement addUser;

	@FindBy(xpath = "//mat-label[text()='Category ']/../../..//mat-select//div//div//div")
	public WebElement Category_DrpDwn;

	@FindBy(xpath = "//mat-label[text()='Asset Type ']/../../..//mat-select//div//div//div")
	public WebElement AssetType_DrpDwn;

	@FindBy(xpath = "//input[@placeholder='Service Name']")
	public WebElement ServiceName;

	@FindBy(xpath = "//input[@placeholder='Description']")
	public WebElement Description;

	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement status;
	
	
	@FindBy(xpath = "(//span[text()='Inactive'])[1]")
	public WebElement Inactive;
	

	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement SubmitButton;

	@FindBy(xpath = "//div[@aria-label='Asset Maintenance Service added successfully']")
	public WebElement service_map_Added_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex. Asset Type']")
	public WebElement Search_box;

	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;

	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;

	@FindBy(xpath = "//div[@aria-label='Asset Maintenance Service updated successfully']")
	public WebElement service_map_updated_SuccessMsg;

	@FindBy(xpath = "//span[contains(text(),'Filter')]")
	public WebElement Filter_Btn;

	@FindBy(xpath = "//span[text()='Clear Filter']")
	public WebElement Clear_btn;

	WebDriverWait wait = new WebDriverWait(driver, 10);

	public ServiceMap(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void navigate_to_service_map_page() throws Exception {
		normalwait(3000);
		elementClick(AdministrationDrpDwn);
		elementClick(Service_Map);
	}

	public void click_on_add_button() throws Exception {

		normalwait(5000);
		elementClick(addUser);
	}

	public void fill_the_mandatory_fields() throws Exception {

		normalwait(3000);
		Select_DrpDwn(Category_DrpDwn, "test");
		normalwait(3000);
		Select_DrpDwn(AssetType_DrpDwn, "Equipment");
		normalwait(3000);
		elementSendKeys(ServiceName, "rubyss");
		normalwait(3000);
		elementSendKeys(Description, "engines");
		normalwait(3000);
		Select_DrpDwn(status, "Active");
	}

	public void submit_button_in_service_map() throws Exception {

		normalwait(5000);
		elementClick(SubmitButton);
	}

	public void service_map_added_successfully_message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(service_map_Added_SuccessMsg));
		Assert.assertTrue(service_map_Added_SuccessMsg.isDisplayed());
		System.out.println(" service_map Added successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();
	}

	public void search_the_service_map() throws Exception {


		normalwait(5000);
		elementSendKeys(Search_box, "rubyss");
	}

	public void edit_option_in_service_map() throws Exception {

		elementClick(select_DrpDwn);
		elementClick(edit_DrpDwn);
	}

	public void edit_the_fields_in_service_map() throws Exception {

		normalwait(3000);
		
//		elementSendKeys(status, "Inactive");
//      Select_DrpDwn(status, "Active");
		elementClick(status);
		elementClick(Inactive);
	}

	public void submit_button_in_service_map_page() throws Exception {

		normalwait(3000);
		elementClick(SubmitButton);
	}

	public void service_map_updated_successfully_message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(service_map_updated_SuccessMsg));
		Assert.assertTrue(service_map_updated_SuccessMsg.isDisplayed());
		System.out.println(" service_map Updated successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();
	}

	public void click_on_filter_button() throws Exception {

		normalwait(2000);
		elementClick(Filter_Btn);

	}

	public void give_the_required_details_in_service_map() throws Exception {

		normalwait(3000);
		Select_DrpDwn(Category_DrpDwn, "test");
		normalwait(3000);
		Select_DrpDwn(AssetType_DrpDwn, "Equipment");
	}

	public void clear_filter_in_service_map() throws Exception {

		normalwait(3000);
		actionClickElement(Clear_btn);
		Robot rob = new Robot();
        rob.keyPress(KeyEvent.VK_ESCAPE);
        rob.keyRelease(KeyEvent.VK_ESCAPE); 
	}

}
