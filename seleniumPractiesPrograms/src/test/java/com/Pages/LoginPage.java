package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;

	// Locators
	private By username = By.id("username");
	private By password = By.id("password");
	private By loginButton = By.id("login");

	// constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	// Login Method
	public void enterusername(String user) {
		driver.findElement(username).sendKeys(user);
	}
	public void enterpassword(String pass) {
		driver.findElement(password).sendKeys(pass);
	}
	public void clickLogin() {
		driver.findElement(loginButton).click();
	}
	
	public void login(String user, String pass) {
		enterusername(user);
		enterpassword(pass);
		clickLogin();
	}

}
