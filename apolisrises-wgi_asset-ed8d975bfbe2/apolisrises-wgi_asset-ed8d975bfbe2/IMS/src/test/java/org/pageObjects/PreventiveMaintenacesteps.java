package org.pageObjects;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.List;

import org.baseclass.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.stepDef.StepDefinition;

import com.github.javafaker.*;

import junit.framework.Assert;

public class PreventiveMaintenacesteps extends BaseClass {

	// public WebDriver driver;

	@FindBy(xpath = "//mat-icon[text()='arrow_drop_down']/..//span[text()='Preventive Maintenance']")
	public WebElement preventDropdown;

	@FindBy(xpath = "(//a[text()='Status'])[2]")
	public WebElement preventStatus;

	@FindBy(xpath = "//body[1]/div[2]/div[2]/div[1]/div[1]/div[1]/a[2]")
	public WebElement preventSubDivision;

	@FindBy(xpath = "//body[1]/div[2]/div[2]/div[1]/div[1]/div[1]/a[3]")
	public WebElement preventChecklist;

	@FindBy(xpath = "//body[1]/div[2]/div[2]/div[1]/div[1]/div[1]/a[4]")
	public WebElement preventGeneralClean;

	@FindBy(xpath = "//div[contains(text(),'Preventive Maintenance Status')]")
	public WebElement statusHeader;

	@FindBy(xpath = "//span[contains(text(),'Add ')]")
	public WebElement addButtoon;

	@FindBy(xpath = "//input[1]")
	public WebElement searchBox;

	@FindBy(xpath = "//input[@placeholder='Status Name']")
	public WebElement StatusName_Input;

	@FindBy(xpath = "//mat-label[text()='Label Color ']/../../..//mat-select//div//div//div")
	public WebElement Label_DrpDwn;

	@FindBy(xpath = "//mat-label[text()='Status ']/../../..//mat-select//div//div//div")
	public WebElement Status_DrpDwn;

	@FindBy(xpath = "//span[contains(text(),'Green')]")
	public WebElement greenLabel;

	@FindBy(xpath = "//body/app-root[1]/app-layout-main[1]/mat-sidenav-container[1]/mat-sidenav-content[1]/main[1]/app-checkliststatus-add[1]/form[1]/div[1]/div[1]/div[1]/mat-card[1]/mat-card-content[1]/div[1]/div[1]/div[3]/p[1]/mat-form-field[1]/div[1]/div[1]/div[1]")
	public WebElement status;

	@FindBy(xpath = "//span[contains(text(),'Active')]")
	public WebElement activeStatus;

	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement SubmitButton;

	@FindBy(xpath = "//div[@aria-label='Status added successfully']")
	public WebElement Status_Added_SuccessMsg;

	@FindBy(xpath = "//div[@aria-label='Status updated successfully']")
	public WebElement Status_Edited_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex. Status Name']")
	public WebElement Search_box;

	@FindBy(xpath = "//span[text()='Select']/..//mat-icon[text()='arrow_drop_down']")
	public WebElement Edit_DrpDwn;

	@FindBy(xpath = "//mat-icon[text()='edit']")
	public WebElement Edit_Icon;

	@FindBy(xpath = "(//table//tbody//tr//td)[1]")
	public WebElement Statusname_verify;

	@FindBy(xpath = "(//table//tbody//tr//td)[3]")
	public WebElement PMCL_name_verify;

	@FindBy(xpath = "(//table//tbody//tr//td)[2]")
	public WebElement Status_Verify;

	@FindBy(xpath = "(//table//tbody//tr//td)[3]//div//span")
	public WebElement SubDivision_Status_Verify;

	@FindBy(xpath = "(//a[text()='Subdivision'])[2]")
	public WebElement PM_Subdivision;

	@FindBy(xpath = "//input[@placeholder='Subdivision Name']")
	public WebElement SubdivisionName_Input;

	@FindBy(xpath = "//input[@placeholder='Description']")
	public WebElement Description_Input;

	@FindBy(xpath = "//div[@aria-label='Subdivision added successfully']")
	public WebElement Subdivision_Added_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex. Subdivision Name']")
	public WebElement Subdivision_Search_box;

	@FindBy(xpath = "//div[@aria-label='Subdivision updated successfully']")
	public WebElement Subdivision_Edited_SuccessMsg;

	@FindBy(xpath = "//a[text()='PM Program Checklist' and @routerlinkactive='active']")
	public WebElement PM_Program_CheckList;

	@FindBy(xpath = "//mat-label[text()='Property ']/../../..//mat-select//div//div//div")
	public WebElement PM_PropertyDrpDwn;

	@FindBy(xpath = "//mat-label[text()='Subdivision ']/../../..//mat-select//div//div//div")
	public WebElement PM_SubDivisionDrpDwn;

	@FindBy(xpath = "//input[@placeholder='Name']")
	public WebElement ProgramCL_Name_Input;

	@FindBy(xpath = "//div[@aria-label='PM Program Checklist added successfully']")
	public WebElement ProgramCL_Added_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex. Name']")
	public WebElement ProgramCL_Search_box;

	@FindBy(xpath = "//div[@aria-label='PM Program Checklist updated successfully']")
	public WebElement ProgramCL_Edited_SuccessMsg;

	@FindBy(xpath = "(//table//tbody//tr//td)[3]")
	public WebElement Subdivision_Status_Verify;

	@FindBy(xpath = "//a[text()='PM Program General Clean' and @routerlinkactive='active']")
	public WebElement PM_Program_GeneralClean;

	@FindBy(xpath = "//span[contains(text(),'Add New PM Entry')]")
	public WebElement Add_NewPM_Entry;

	@FindBy(xpath = "//mat-label[text()='Room Number ']/../../..//mat-select//div//div//div")
	public WebElement PM_RoomNumberDrpDwn;

	@FindBy(xpath = "//button[@aria-label='Open calendar']//span")
	public WebElement PM_DatePicker;

	@FindBy(xpath = "//button[@aria-label='Choose month and year']//span//div")
	public WebElement Month_DropDown;

	@FindBy(xpath = "//textarea[@placeholder='Remarks']")
	public WebElement Reamrks;

	@FindBy(xpath = "//mat-label[contains(text(),'Room Status')]/../../..//mat-select//div//div//div")
	public WebElement PM_RoomStatusDrpDwn;

	@FindBy(xpath = "//span[text()='Save']")
	public WebElement Save_Btn;

	@FindBy(xpath = "//span[contains(text(),'Choose Before Image')]")
	public WebElement Choose_Before_Image;

	@FindBy(xpath = "//span[contains(text(),' Choose After Image ')]")
	public WebElement Choose_After_Image;

	@FindBy(xpath = "//div[@aria-label='Preventive Maintenance Program General Clean saved successfully']")
	public WebElement PMPGC_Saved_SuccessMsg;

	@FindBy(xpath = "//div[@aria-label='Preventive Maintenance Program General Clean submitted successfully']")
	public WebElement PMPGC_Submit_SuccessMsg;

	@FindBy(xpath = "//input[@placeholder='Ex. Property Name']")
	public WebElement PMPGC_Search_box;

	@FindBy(xpath = "//a[text()=' Approve ']")
	public WebElement Approve_Btn;

	@FindBy(xpath = "//div[@aria-label='Preventive Maintenance Program General Clean approved successfully']")
	public WebElement PMPGC_Approved_SuccessMsg;

	@FindBy(xpath = "(//table//tbody//tr)[1]//td[7]")
	public WebElement PMGC_Status;

	@FindBy(xpath = "//a[text()=' Reject ']")
	public WebElement Reject_Btn;

	@FindBy(xpath = "//textarea[@placeholder='Reason for reject']")
	public WebElement Reject_textBox;

	@FindBy(xpath = "//span[text()=' Submit ']")
	public WebElement Reject_Submit_Btn;

	@FindBy(xpath = "//div[@aria-label='Preventive Maintenance Program General Clean rejected successfully']")
	public WebElement PMPGC_Rejected_SuccessMsg;

	@FindBy(xpath = "//span[text()=' Approve ']")
	public WebElement Approve_Button;

	@FindBy(xpath = "//span[text()=' Reject ']")
	public WebElement Reject_Button;

	@FindBy(xpath = "(//input[@type='checkbox'])[1]")
	public WebElement FirstRow_CB;

	@FindBy(xpath = "//a[text()=' View ']//mat-icon")
	public WebElement View_Btn;

	@FindBy(xpath = "//span[contains(text(),'Export')]")
	public WebElement Export_Btn;

	@FindBy(xpath = "//span[text()='Download PDF']")
	public WebElement Download_Pdf_Btn;

	@FindBy(xpath = "//span[text()='Back']")
	public WebElement Back_Btn;

	@FindBy(xpath = "//span[text()=' Cancel']")
	public WebElement Cancel_btn;

	@FindBy(xpath = "//span[contains(text(),'Filter')]")
	public WebElement Filter_Btn;

	@FindBy(xpath = "//mat-label[text()='Status']/../../..//mat-select//div//div//div")
	public WebElement PM_StatusDrpDwn;

	@FindBy(xpath = "//table//tbody//tr//td[contains(@class,'propertiesName')]")
	public WebElement Grid_propertiesname;

	@FindBy(xpath = "//table//tbody//tr//td[contains(@class,'roomNumber')]//a")
	public WebElement Grid_Roomnumber;

	@FindBy(xpath = "//table//tbody//tr//td[contains(@class,'checkliststatus')]")
	public WebElement Grid_RoomStatus;

	@FindBy(xpath = "//table//tbody//tr//td[contains(@class,'save_flag')]")
	public WebElement Grid_Status;

	@FindBy(xpath = "//span[text()='Clear Filter']")
	public WebElement Clear_btn;

	@FindBy(xpath = "(//table//tbody//tr//td//div//span)[1]")
	public WebElement PMCL_Status_Verify;

	@FindBy(xpath = "//span[text()='Saved | ']")
	public WebElement Saved_Btn;

	@FindBy(xpath = "//span[text()='Submitted | ']")
	public WebElement Submitted_btn;

	@FindBy(xpath = "//span[text()='Approved | ']")
	public WebElement Apprroved_Btn;

	@FindBy(xpath = "//span[text()='Rejected | ']")
	public WebElement Rejected_Btn;

	@FindBy(xpath = "//table//tbody//tr")
	public List<WebElement> Row_Count;

	public void verify_pmcl_filter() throws Exception {
		normalwait(2000);
		elementClick(Filter_Btn);
		normalwait(2000);
		Select_DrpDwn(PM_PropertyDrpDwn, "COURTYARD EDGEWATER NYC AREA");
		normalwait(2000);
		Select_DrpDwn(PM_SubDivisionDrpDwn, "Bedroom");
		normalwait(2000);
		int Row_Size = Row_Count.size();
		for (int i = 1; i < Row_Size; i++) {
			WebElement Property_Name = driver.findElement(By.xpath("(//table//tbody//tr)[" + Row_Size + "]//td[1]"));
			Assert.assertEquals(Property_Name.getText().trim(), "COURTYARD EDGEWATER NYC AREA");
			System.out.println("Property_Name Is Getting Displayed As per the Filter");
		}

		for (int i = 1; i < Row_Size; i++) {
			WebElement SubDivision = driver.findElement(By.xpath("(//table//tbody//tr)[" + Row_Size + "]//td[2]"));
			Assert.assertEquals(SubDivision.getText().trim(), "Bedroom");
			System.out.println("SubDivision Is Getting Displayed As per the Filter");
		}

		actionClickElement(ProgramCL_Search_box);
	}

	public void verify_Removed_filter() throws Exception {
		elementClick(Rejected_Btn);
		normalwait(1000);
		int Row_Size = Row_Count.size();
		for (int i = 1; i < Row_Size; i++) {
			WebElement Status = driver.findElement(By.xpath("(//table//tbody//tr)[" + Row_Size + "]//td[7]"));
			Assert.assertEquals(Status.getText().trim(), "Rejected");
			System.out.println("Table Displaying only  Removed Records AS expected");
		}
	}

	public void verify_approved_filter() throws Exception {
		elementClick(Apprroved_Btn);
		normalwait(1000);
		int Row_Size = Row_Count.size();
		for (int i = 1; i < Row_Size; i++) {
			WebElement Status = driver.findElement(By.xpath("(//table//tbody//tr)[" + Row_Size + "]//td[7]"));
			Assert.assertEquals(Status.getText().trim(), "Approved");
			System.out.println("Table Displaying only Apprroved Records AS expected");
		}
	}

	public void verify_submitted_filter() throws Exception {
		elementClick(Submitted_btn);
		normalwait(1000);
		int Row_Size = Row_Count.size();
		for (int i = 1; i < Row_Size; i++) {
			WebElement Status = driver.findElement(By.xpath("(//table//tbody//tr)[" + Row_Size + "]//td[7]"));
			Assert.assertEquals(Status.getText().trim(), "Submitted");
			System.out.println("Table Displaying only Submitted Records AS expected");
		}
	}

	public void verify_saved_filter() throws Exception {
		elementClick(Saved_Btn);
		normalwait(1000);
		int Row_Size = Row_Count.size();
		for (int i = 1; i < Row_Size; i++) {
			WebElement Status = driver.findElement(By.xpath("(//table//tbody//tr)[" + Row_Size + "]//td[7]"));
			Assert.assertEquals(Status.getText().trim(), "Saved");
			System.out.println("Table Displaying only Saved Records AS expected");
		}
	}

	public void validate_filter_func() throws Exception {
		normalwait(2000);
		elementClick(Filter_Btn);
		normalwait(2000);
		Select_DrpDwn(PM_PropertyDrpDwn, "COURTYARD EDGEWATER NYC AREA");
		normalwait(2000);
		Select_DrpDwn(PM_RoomNumberDrpDwn, "443");
		normalwait(2000);
		Select_DrpDwn(PM_RoomStatusDrpDwn, "Christine Shields");
		normalwait(2000);
		Select_DrpDwn(PM_StatusDrpDwn, " Saved");
		normalwait(2000);
		actionClickElement(PMPGC_Search_box);
		normalwait(2000);
		Assert.assertEquals(Grid_propertiesname.getText().trim(), "COURTYARD EDGEWATER NYC AREA");
		Assert.assertEquals(Grid_Roomnumber.getText().trim(), "443");
		Assert.assertEquals(Grid_RoomStatus.getText().trim(), "Christine Shields");
		Assert.assertEquals(Grid_Status.getText().trim(), "Saved");
		elementClick(Filter_Btn);
		normalwait(3000);
		actionClickElement(Clear_btn);
		normalwait(3000);
		actionClickElement(PMPGC_Search_box);
		normalwait(2000);

	}

	public void verify_export() throws Exception {
		elementClick(FirstRow_CB);
		normalwait(1000);
		actionClickElement(Export_Btn);
		normalwait(3000);
		Assert.assertTrue(isFileDownloaded(StepDefinition.DownloadPath, "PM-Program-General-Clean_export_"));
		System.out.println("Expected File Got Downloaded");

	}

	public void verify_view_attributes() throws Exception {
		elementClick(Edit_DrpDwn);
		normalwait(2000);
		elementClick(View_Btn);
		normalwait(3000);
		Assert.assertTrue(Export_Btn.isDisplayed());
		Assert.assertTrue(Download_Pdf_Btn.isDisplayed());
		Assert.assertTrue(Back_Btn.isDisplayed());
		Assert.assertTrue(Cancel_btn.isDisplayed());
		System.out.println("Export,back,Cancel,Downloadpdf Buttons Are displayed As expected");

		closeBrowser();

	}

	public void Verify_PMGC_ApproveBtn() throws Exception {
		elementSendKeys(PMPGC_Search_box, "COURTYARD EDGEWATER NYC AREA" + Keys.ENTER);
		normalwait(2000);
		elementClick(FirstRow_CB);
		normalwait(2000);
		elementClick(Approve_Button);
		wait.until(ExpectedConditions.visibilityOf(PMPGC_Approved_SuccessMsg));
		Assert.assertTrue(PMPGC_Approved_SuccessMsg.isDisplayed());
		System.out.println(
				"Preventive Maintenance Program General Clean Approved successfully Msg Is  Displayed As Expected");
		screenShot();
		normalwait(2000);
		PMPGC_Search_box.sendKeys(Keys.ENTER);
		normalwait(2000);
		Assert.assertEquals("Approved", PMGC_Status.getText().trim());
		System.out.println("Approved Status Is reflected on the table");
	}

	public void Verify_PMGC_RejectBtn() throws Exception {
		PMPGC_Search_box.sendKeys(Keys.ENTER);
		normalwait(2000);
		elementClick(FirstRow_CB);
		normalwait(2000);
		elementClick(Reject_Button);
		elementSendKeys(Reject_textBox, "Rejected");
		elementClick(Reject_Submit_Btn);
		wait.until(ExpectedConditions.visibilityOf(PMPGC_Rejected_SuccessMsg));
		Assert.assertTrue(PMPGC_Rejected_SuccessMsg.isDisplayed());
		screenShot();
		System.out.println(
				"Preventive Maintenance Program General Clean Rejected successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		PMPGC_Search_box.sendKeys(Keys.ENTER);
		Assert.assertEquals("Rejected", PMGC_Status.getText().trim());
		System.out.println("Rejected Status Is reflected on the table");
	}

	public void Verify_PMGC_Reject() throws Exception {
		PMPGC_Search_box.sendKeys(Keys.ENTER);
		elementClick(Edit_DrpDwn);
		normalwait(2000);
		elementClick(Reject_Btn);
		normalwait(2000);
		elementSendKeys(Reject_textBox, "Rejected");
		elementClick(Reject_Submit_Btn);
		wait.until(ExpectedConditions.visibilityOf(PMPGC_Rejected_SuccessMsg));
		Assert.assertTrue(PMPGC_Rejected_SuccessMsg.isDisplayed());
		screenShot();
		System.out.println(
				"Preventive Maintenance Program General Clean Rejected successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		PMPGC_Search_box.sendKeys(Keys.ENTER);
		Assert.assertEquals("Rejected", PMGC_Status.getText().trim());
		System.out.println("Rejected Status Is reflected on the table");
	}

	public void Verify_PMGC_Approve() throws Exception {
		PMPGC_Search_box.sendKeys(Keys.ENTER);
		normalwait(2000);
		elementClick(Edit_DrpDwn);
		normalwait(2000);
		elementClick(Approve_Btn);
		wait.until(ExpectedConditions.visibilityOf(PMPGC_Approved_SuccessMsg));
		Assert.assertTrue(PMPGC_Approved_SuccessMsg.isDisplayed());
		screenShot();
		System.out.println(
				"Preventive Maintenance Program General Clean Approved successfully Msg Is  Displayed As Expected");
		normalwait(2000);
		PMPGC_Search_box.sendKeys(Keys.ENTER);
		normalwait(2000);
		Assert.assertEquals("Approved", PMGC_Status.getText().trim());
		System.out.println("Approved Status Is reflected on the table");
	}

	public void editPMPGC_values() throws Exception {
		PMPGC_Search_box.sendKeys(Keys.ENTER);
		normalwait(3000);
		elementClick(Edit_DrpDwn);
		normalwait(2000);
		elementClick(Edit_Icon);
		normalwait(5000);
//		Select_DrpDwn(PM_RoomNumberDrpDwn,"422");
		normalwait(2000);
	}

	public void verify_SubmitPMPGC_successmsg() throws Exception {
//		elementSendKeys(PMPGC_Search_box, StepDefinition.Subdivision_Name +Keys.ENTER);	
		elementClick(SubmitButton);
		wait.until(ExpectedConditions.visibilityOf(PMPGC_Submit_SuccessMsg));
		Assert.assertTrue(PMPGC_Submit_SuccessMsg.isDisplayed());
		screenShot();
		System.out.println(
				"Preventive Maintenance Program General Clean submitted successfully Msg Is  Displayed As Expected");
		normalwait(5000);

	}

	public void verify_SavePMPGC_successmsg() throws Exception {
		elementClick(Save_Btn);
		wait.until(ExpectedConditions.visibilityOf(PMPGC_Saved_SuccessMsg));
		screenShot();
		Assert.assertTrue(PMPGC_Saved_SuccessMsg.isDisplayed());
		System.out.println(
				"Preventive Maintenance Program General Clean saved successfully Msg Is  Displayed As Expected");
		normalwait(5000);

	}

	public void select_checkbox(String checkbox) throws Exception {
		WebElement CB = driver.findElement(By.xpath("//div[text()=' " + checkbox + " ']/..//input[@type='checkbox']"));
		elementClick(CB);
	}

	public void upload_files_before(String Filename, String FilePath) throws Exception {
		elementClick(Choose_Before_Image);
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
	}

	public void upload_files_after(String Filename, String FilePath) throws Exception {
		elementClick(Choose_After_Image);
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
	}

	public void PM_Data_Picker(String year, String Month, String Date) throws Exception {
		elementClick(PM_DatePicker);
		elementClick(Month_DropDown);
		WebElement Year = driver.findElement(By.xpath("//div[contains(text(),'" + year + "')]"));
		elementClick(Year);
		WebElement month = driver.findElement(By.xpath("//div[contains(text(),'" + Month + "')]"));
		elementClick(month);
		WebElement date = driver.findElement(By.xpath("//div[text()=' " + Date + " ']"));
		elementClick(date);

	}

	public void add_program_generalclean() throws Exception {
		normalwait(2000);
		actionClickElement(Add_NewPM_Entry);
		normalwait(4000);
		Select_DrpDwn(PM_PropertyDrpDwn, "RESIDENCE INN");
		normalwait(2000);
		Select_DrpDwn(PM_RoomNumberDrpDwn, "123");
		normalwait(2000);
		Select_DrpDwn(PM_RoomStatusDrpDwn, "Christine Shields");
		normalwait(2000);
		elementSendKeys(Reamrks, "Automation");

	}

	public void navigate_to_pm_program_generalclean() throws Exception {
		elementClick(preventDropdown);
		elementClick(PM_Program_GeneralClean);
	}

	public void verify_EditProgramCL_successmsg() throws Exception {
		elementClick(SubmitButton);
		wait.until(ExpectedConditions.visibilityOf(ProgramCL_Edited_SuccessMsg));
		Assert.assertTrue(ProgramCL_Edited_SuccessMsg.isDisplayed());
		screenShot();
		System.out.print("PM Program Checklist Edited successfully Msg Is  Displayed As Expected");
		normalwait(5000);

	}

	public void edit_pmprogramcl_values(String Status_Name) throws Exception {
		elementSendKeys(ProgramCL_Search_box, StepDefinition.Program_CL_Name + Keys.ENTER);
		normalwait(2000);
		elementClick(Edit_DrpDwn);
		elementClick(Edit_Icon);
		normalwait(2000);
		Select_DrpDwn(Status_DrpDwn, "Inactive");
		normalwait(1000);
	}

	public void verify_addprogramcl_successmsg() throws Exception {
		elementClick(SubmitButton);
		wait.until(ExpectedConditions.visibilityOf(ProgramCL_Added_SuccessMsg));
		Assert.assertTrue(ProgramCL_Added_SuccessMsg.isDisplayed());
		screenShot();
		System.out.println("PM Program Checklist added successfully Msg Is  Displayed As Expected");
		normalwait(5000);

	}

	public void add_program_checklist(String Status_Name) throws Exception {
		normalwait(2000);
		actionClickElement(addButtoon);
		normalwait(4000);
		Select_DrpDwn(PM_PropertyDrpDwn, "HAMPTON INN WEST SPRINGFIELD");
		Select_DrpDwn(PM_SubDivisionDrpDwn, "Bedroom");
		elementSendKeys(ProgramCL_Name_Input, StepDefinition.Program_CL_Name);
		elementSendKeys(Description_Input, StepDefinition.Program_CL_Name);
		Select_DrpDwn(Status_DrpDwn, "Active");

	}

	public void navigate_to_pm_programchecklist() throws Exception {
		elementClick(preventDropdown);
		elementClick(PM_Program_CheckList);
	}

	public void verify_subdivision_pmvalues(String Status_Name) throws Exception {
		normalwait(4000);
		elementSendKeys(Subdivision_Search_box, Status_Name + Keys.ENTER);
		normalwait(2000);
		Assert.assertEquals(Statusname_verify.getText().trim(), Status_Name);
		Assert.assertEquals(SubDivision_Status_Verify.getText().trim(), "Inactive");
		System.out.println("Name And Status Are Updated As Expected");

	}

	public void verify_pmcl_values(String Status_Name) throws Exception {
		normalwait(4000);
		elementSendKeys(ProgramCL_Search_box, Status_Name + Keys.ENTER);
		Assert.assertEquals(PMCL_name_verify.getText().trim(), Status_Name);
		Assert.assertEquals(PMCL_Status_Verify.getText().trim(), "Inactive");
		System.out.println("Name And Status Are Updated As Expected");

	}

	public void verify_Editsubdivision_successmsg() throws Exception {
		elementClick(SubmitButton);
		wait.until(ExpectedConditions.visibilityOf(Subdivision_Edited_SuccessMsg));
		Assert.assertTrue(Subdivision_Edited_SuccessMsg.isDisplayed());
		screenShot();
		System.out.println("Subdivision Edited successfully Msg Is  Displayed As Expected");
		normalwait(3000);

	}

	public void edit_pmsubdivision_values(String Status_Name) throws Exception {
		elementSendKeys(Subdivision_Search_box, StepDefinition.Subdivision_Name + Keys.ENTER);
		elementClick(Edit_DrpDwn);
		elementClick(Edit_Icon);
		normalwait(1000);
		Select_DrpDwn(Status_DrpDwn, "Inactive");
		normalwait(1000);
	}

	public void verify_addsubdivision_successmsg() throws Exception {
		elementClick(SubmitButton);
		wait.until(ExpectedConditions.visibilityOf(Subdivision_Added_SuccessMsg));
		Assert.assertTrue(Subdivision_Added_SuccessMsg.isDisplayed());
		System.out.println("Subdivision added successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		screenShot();

	}

	public void add_subdivision(String Status_Name) throws Exception {
		Thread.sleep(2000);
		actionClickElement(addButtoon);
		elementSendKeys(SubdivisionName_Input, StepDefinition.Subdivision_Name);
		Thread.sleep(2000);
		elementSendKeys(Description_Input, StepDefinition.Subdivision_Name);
		Thread.sleep(1000);
		Select_DrpDwn(Status_DrpDwn, "Active");
		Thread.sleep(1000);

	}

	public void navigate_to_pm_subdivision() throws Exception {
		elementClick(preventDropdown);
		elementClick(PM_Subdivision);
	}

	public void verify_status_pmvalues(String Status_Name) throws Exception {
		normalwait(4000);
		elementSendKeys(Search_box, Status_Name + Keys.ENTER);
		normalwait(2000);
		Assert.assertEquals(Statusname_verify.getText().trim(), Status_Name);
		Assert.assertEquals(Status_Verify.getText().trim(), "Inactive");
		System.out.println("Name And Status Are Updated As Expected");

	}

	public void edit_pmstatus_values(String Status_Name) throws Exception {
		elementSendKeys(Search_box, Status_Name + Keys.ENTER);
		elementClick(Edit_DrpDwn);
		elementClick(Edit_Icon);
		Thread.sleep(2000);
		Select_DrpDwn(Label_DrpDwn, "Orange");
		Thread.sleep(1000);
		Select_DrpDwn(Status_DrpDwn, "Inactive");
		Thread.sleep(1000);
	}

	public PreventiveMaintenacesteps(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void navigate_to_pm_status() throws Exception {
		elementClick(preventDropdown);
		elementClick(preventStatus);
	}

	public void add_status() throws Exception {
		normalwait(4000);
		actionClickElement(addButtoon);

	}

	public void mandatory_fields(String Status_Name) throws Exception {

		elementSendKeys(StatusName_Input, StepDefinition.Status_Name);
		Thread.sleep(2000);
		Select_DrpDwn(Label_DrpDwn, "Blue");
		Thread.sleep(1000);
		Select_DrpDwn(Status_DrpDwn, "Active");
		Thread.sleep(1000);

	}

	WebDriverWait wait = new WebDriverWait(driver, 10);

	public void verify_addstatus_successmsg() throws Exception {
		elementClick(SubmitButton);
		wait.until(ExpectedConditions.visibilityOf(Status_Added_SuccessMsg));
		Assert.assertTrue(Status_Added_SuccessMsg.isDisplayed());
		screenShot();
		System.out.println("Status added successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		

	}

	public void verify_Editstatus_successmsg() throws Exception {
		elementClick(SubmitButton);
		wait.until(ExpectedConditions.visibilityOf(Status_Edited_SuccessMsg));
		Assert.assertTrue(Status_Edited_SuccessMsg.isDisplayed());
		screenShot();
		System.out.print("Status Edited successfully Msg Is  Displayed As Expected");
		normalwait(5000);
		
	}

}
