package org.pom;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

public class AssetType extends BaseClass {

	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='Administration']")
	public WebElement AdministrationDrpDwn;

	@FindBy(xpath = "//a[text()=' Asset Type']")
	public WebElement Asset_Type;

	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement addUser;

	@FindBy(xpath = "//mat-label[text()='Category ']/../../..//mat-select")
	public WebElement Category_DrpDwn;

	@FindBy(xpath = "//input[@placeholder='Asset Type']")
	public WebElement assetType;

	@FindBy(xpath = "//input[@placeholder='Description']")
	public WebElement description;

	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement status;

	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement SubmitButton;

	@FindBy(xpath = "//div[@aria-label='Asset Type added successfully']")
	public WebElement asset_Type_Added_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex. Asset Type']")
	public WebElement Search_box;

	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;

	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;

	@FindBy(xpath = "//div[@aria-label='Asset Type updated successfully']")
	public WebElement asset_Type_Updated_SuccessMsg;

	WebDriverWait wait = new WebDriverWait(driver, 10);

	public AssetType(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void navigate_to_Asset_Type_Page() throws Exception {
		normalwait(3000);
		elementClick(AdministrationDrpDwn);
		elementClick(Asset_Type);
	}

	public void click_Add_Btn() throws Exception {

		normalwait(3000);
		elementClick(addUser);
	}

	public void enter_Mandatory_Fields() throws Exception {

		normalwait(3000);
		Select_DrpDwn(Category_DrpDwn, "Java");
		normalwait(3000);
		elementSendKeys(assetType, "python3");
		elementSendKeys(description, "testing");
		normalwait(3000);
		Select_DrpDwn(status, "Active");
	}

	public void submit_Button() throws Exception {

		normalwait(5000);
		elementClick(SubmitButton);
	}

	public void asset_Type_Added_Successfully_Message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(asset_Type_Added_SuccessMsg));
		Assert.assertTrue(asset_Type_Added_SuccessMsg.isDisplayed());
		System.out.println(" asset Type Added successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();
	}

	public void search_the_Asset_Type() throws Exception {

		normalwait(5000);
		elementSendKeys(Search_box, "python3");
	}

	public void edit_Option() throws Exception {

		elementClick(select_DrpDwn);
		elementClick(edit_DrpDwn);
	}

	public void edit_All_The_Fields() throws Exception {

		normalwait(3000);
		Select_DrpDwn(Category_DrpDwn, "TAX PERMIT");
		normalwait(3000);
		elementClear(assetType);
		elementSendKeys(assetType, "yxz");
		elementClear(description);
		elementSendKeys(description, "test3");
		normalwait(3000);
		Select_DrpDwn(status, "Inactive");
	}

	public void submit_Btn() throws Exception {

		normalwait(3000);
		elementClick(SubmitButton);
	}

	public void asset_Type_Updated_Successfully_Message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(asset_Type_Updated_SuccessMsg));
		Assert.assertTrue(asset_Type_Updated_SuccessMsg.isDisplayed());
		System.out.println(" asset Type Updated successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();
	}

}
