package org.pom;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

public class AssetCategories extends BaseClass {

	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='Administration']")
	public WebElement AdministrationDrpDwn;

	@FindBy(xpath = "//a[text()=' Asset Categories']")
	public WebElement Asset_Categories;

	@FindBy(xpath = "//span[text()='Add ']")
	public WebElement addUser;

	@FindBy(xpath = "//input[@placeholder='Category Name']")
	public WebElement Category_Name;

	@FindBy(xpath = "//input[@placeholder='Description']")
	public WebElement description;

	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement status;

	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement SubmitButton;

	@FindBy(xpath = "//div[@aria-label='Category added successfully']")
	public WebElement Category_Added_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex. Category Name']")
	public WebElement Search_box;

	@FindBy(xpath = "(//span[text()='Select']/..//mat-icon[text()='arrow_drop_down'])[1]")
	public WebElement select_DrpDwn;

	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement edit_DrpDwn;

	@FindBy(xpath = "//div[@aria-label='Category updated successfully']")
	public WebElement category_Updated_SuccessMsg;

	WebDriverWait wait = new WebDriverWait(driver, 10);

	public AssetCategories(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}

	public void asset_Categories_Page() throws Exception {
		
		
		normalwait(3000);
		
		elementClick(AdministrationDrpDwn);
		elementClick(Asset_Categories);
	}

	public void click_Add_Button() throws Exception {
		normalwait(3000);
		elementClick(addUser);

	}

	public void give_All_The_Details() throws Exception {

		normalwait(3000);
		elementSendKeys(Category_Name, "eclipse3");
		normalwait(3000);
		elementSendKeys(description, "testing");
		Select_DrpDwn(status, "Active");
	}

	public void submit_Button() throws Exception {

		normalwait(5000);
		elementClick(SubmitButton);

	}

	public void added_Successfully_Msg_Displayed() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(Category_Added_SuccessMsg));
		Assert.assertTrue(Category_Added_SuccessMsg.isDisplayed());
		System.out.println(" Category added  successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();

	}

	public void search_Added_Asset_Category() throws Exception {


		elementSendKeys(Search_box, "eclipse3");

	}

	public void edit_Options() throws Exception {

		elementClick(select_DrpDwn);
		elementClick(edit_DrpDwn);
	}

	public void edit_The_Detail() throws Exception {

		normalwait(3000);
		Select_DrpDwn(status, "Inactive");
		normalwait(5000);
		elementClick(SubmitButton);

	}

	public void category_Updated_Successfully_Message() throws Exception {

		wait.until(ExpectedConditions.visibilityOf(category_Updated_SuccessMsg));
		Assert.assertTrue(category_Updated_SuccessMsg.isDisplayed());
		System.out.println(" category updated  successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();
		closeBrowser();

	}

}
