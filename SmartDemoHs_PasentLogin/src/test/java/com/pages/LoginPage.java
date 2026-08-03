package com.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.ConfigReader;

public class LoginPage {

	WebDriver driver;
	WebDriverWait wait; // <-- Declare wait here

	public LoginPage(WebDriver driver) {

		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		this.driver = driver;
	}

	By username = By.xpath("//input[@id='ul-username']");

	By password = By.xpath("//input[@id='ul-password']");

	By loginBtn = By.xpath("//button[@type='submit']");

	public void openWebsite() {

		driver.get(ConfigReader.getProperty("url"));
	}

	public void enterUsername(String uname) {

		driver.findElement(username).clear();
		driver.findElement(username).sendKeys(uname);
	}

	public void enterPassword(String pwd) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(password));
		driver.findElement(password).clear();
		driver.findElement(password).sendKeys(pwd);
	}

	public void clickLogin() {

		wait.until(ExpectedConditions.elementToBeClickable(loginBtn));

		driver.findElement(loginBtn).click();
	}

}
