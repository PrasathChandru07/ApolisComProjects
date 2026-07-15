package org.pageobject;

import org.baseclass.FunctionalLibrary;

/*
 * 
 * Parkroll_BE_Profile.java created on 13-10-2023
 * 
 * @author ID-0942
 * 
 */

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Parkroll_BE_Profile extends FunctionalLibrary{

	@FindBy(xpath = "//a[text()=' Profile ']")
	public WebElement ProfileBtn;
	
	@FindBy(xpath = "//a[text()='Change password?']")
	public WebElement ChangePasswordBtn;
	
	
public WebDriver driver;
	
	public Parkroll_BE_Profile(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	public void ProfilePage() throws Exception {

		normalwait(3000);
		jsClick(ProfileBtn);
		
	}
	
	public void ClickChangePasswordBtn() throws Exception {

		normalwait(3000);
		jsClick(ChangePasswordBtn);
		
	}
	
	public void FillRequiredFields() {

		
		
	}
	
}
