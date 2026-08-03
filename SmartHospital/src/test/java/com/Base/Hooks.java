package com.Base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Hooks {
	
	 public static WebDriver driver;

	    @BeforeMethod
		public void setup() {

	        driver = new ChromeDriver();

	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://demo.smart-hospital.in/site/userlogin");
	    }

	    @AfterMethod
		public void tearDown() {

	        if(driver!=null)
	            driver.quit();
	    }

	}


