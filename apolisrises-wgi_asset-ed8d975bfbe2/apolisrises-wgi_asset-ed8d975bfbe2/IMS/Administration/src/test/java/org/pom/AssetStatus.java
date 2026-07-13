package org.pom;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

public class AssetStatus extends BaseClass {

	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='Administration']")
	public WebElement AdministrationDrpDwn;

	@FindBy(xpath = "//a[text()=' Asset Status']")
	public WebElement Asset_Status;

	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement addUser;

	@FindBy(xpath = "//input[@placeholder='Status Name']")
	public WebElement Status_Name;

	@FindBy(xpath = "//mat-label[text()='Label Color ']/../../..//mat-select//div//div//div")
	public WebElement Label_DrpDwn;

	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement status;

	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement SubmitButton;

	
	@FindBy(xpath = "//div[@aria-label='Asset Status added successfully']")
	public WebElement asset_status_Added_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex. Status Name']")
	public WebElement status_Search_box;

	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;

	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;

	@FindBy(xpath = "//div[@aria-label='Asset Status updated successfully']")
	public WebElement asset_status_Updated_SuccessMsg;

	WebDriverWait wait = new WebDriverWait(driver, 10);

	public AssetStatus(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void navigate_To_Asset_Status_Page() throws Exception {
		normalwait(5000);
		elementClick(AdministrationDrpDwn);
		elementClick(Asset_Status);
	}

	public void add_button() throws Exception {

		normalwait(5000);
		elementClick(addUser);
	}

	public void mandatory_field_sasset_status() throws Exception {

		normalwait(3000);
		elementSendKeys(Status_Name, "postman2");
		Thread.sleep(2000);
		Select_DrpDwn(Label_DrpDwn, "Orange");
		normalwait(3000);
		Select_DrpDwn(status, "Active");

	}

	public void click_on_submit_button() throws Exception {

		normalwait(5000);
		elementClick(SubmitButton);

	}

	public void asset_status_added_successfully_message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(asset_status_Added_SuccessMsg));
		Assert.assertTrue(asset_status_Added_SuccessMsg.isDisplayed());
		System.out.println(" asset status Added successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();

	}

	public void search_the_asset_status() throws Exception {

		normalwait(5000);
		elementSendKeys(status_Search_box, "postman2");
	}

	public void click_on_edit_option() throws Exception {

		elementClick(select_DrpDwn);
		elementClick(edit_DrpDwn);
	}

	public void edit_the_fields_asset_status_page() throws Exception {

		Thread.sleep(3000);
		Select_DrpDwn(Label_DrpDwn, "Blue");
	}

	public void click_on_submit_btn() throws Exception {

		normalwait(3000);
		elementClick(SubmitButton);
	}

	public void asset_status_updated_successfully_message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(asset_status_Updated_SuccessMsg));
		Assert.assertTrue(asset_status_Updated_SuccessMsg.isDisplayed());
		System.out.println(" asset status Updated successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();
		
		closeBrowser();

	}

}
