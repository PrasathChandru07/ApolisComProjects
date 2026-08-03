package com.w2a.testcases;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.w2a.base.TestBase;

public class BankManagerLoginTest extends TestBase {

	@Test
	public void loginAsBankManager() throws InterruptedException {
		
		
		log.debug("Inside Login Test");
		driver.findElement(By.xpath(OR.getProperty("bmlBtn_RXP"))).click();
		Thread.sleep(3000);

		Assert.assertTrue(isElementPresent(By.xpath(OR.getProperty("addCustBtn_XPATH"))));

		log.debug("Login Successfully executed");
		Reporter.log("Login Successfully executed");
		
	}

}
