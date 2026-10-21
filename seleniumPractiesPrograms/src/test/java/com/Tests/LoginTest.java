package com.Tests;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.Pages.LoginPage;
import com.Utils.ExcelReader;

public class LoginTest {

	WebDriver driver;
	LoginPage loginPage;

	@BeforeMethod
	public void setUp() {

		driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://example.com/login");

		loginPage = new LoginPage(driver);
	}

	@Test
	public void LoginValidTest() {

		loginPage.login("admin", "admin123");

		Assert.assertTrue(driver.getTitle().contains("Dashboard"));

	}
	
	@AfterMethod
	public void tearDown() {
		if(driver != null) {
			driver.quit();
		}
	}
	
	@Test
	public void loginTest() throws Exception {
		
		String username = ExcelReader.getData("TestData.xlsx", "Login", 1, 0);
		
		String password = ExcelReader.getData("TestData.xlsx", "Login", 1, 1);
	}

}
