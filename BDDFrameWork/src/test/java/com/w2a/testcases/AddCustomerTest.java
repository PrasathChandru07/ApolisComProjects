package com.w2a.testcases;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.w2a.base.TestBase;
import com.w2a.utilities.TestUtilTimeStamp;

public class AddCustomerTest extends TestBase {

	@Test(dataProvider = "getData")
	public void addCustomer(String firstName, String lastName, String postCode, String aleartText)
			throws InterruptedException {

		driver.findElement(By.xpath(OR.getProperty("addCustBtn_XPATH"))).click();

		driver.findElement(By.xpath(OR.getProperty("firstname_XPATH"))).sendKeys(firstName);

		driver.findElement(By.xpath(OR.getProperty("lastname_XPATH"))).sendKeys(lastName);

		driver.findElement(By.xpath(OR.getProperty("postcode_XPATH"))).sendKeys(postCode);

		driver.findElement(By.xpath(OR.getProperty("addbtn_XPATH"))).click();

		Alert alert = wait.until(ExpectedConditions.alertIsPresent());

		Assert.assertTrue(alert.getText().contains(aleartText));

		Thread.sleep(3000);

		alert.accept();

		// Take Screenshot
		String path = TestUtilTimeStamp.captureScreenshot(driver, "AddCustomerTest");

		// Add Screenshot to ReportNG
		Reporter.log("<br>");
		Reporter.log("<a target=\"_blank\" href=\"" + path + "\">Screenshot</a>");
		Reporter.log("<br>");
		Reporter.log("<img src=\"" + path + "\" height=\"200\" width=\"200\"/>");

		Thread.sleep(3000);
	}

	@DataProvider()
	public Object[][] getData() {

		String sheetName = "AddCustomerTest";

		int rows = excel.getRowCount(sheetName);
		int cols = excel.getColumnCount(sheetName);

		System.out.println("Rows : " + rows);
		System.out.println("Cols : " + cols);

		Object[][] data = new Object[rows - 1][cols];

		for (int rowNum = 2; rowNum <= rows; rowNum++) {

			for (int colNum = 0; colNum < cols; colNum++) {

				data[rowNum - 2][colNum] = excel.getCellData(sheetName, colNum, rowNum);

				System.out.print(data[rowNum - 2][colNum] + " | ");
			}

			System.out.println();
		}

		return data;
	}
}