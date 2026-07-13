package org.contentValidationPageObject;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/*
* 
* StaticPage.java created on 17-07-2022
* 
* @author ID-0942
* 
*/
public class StaticPage extends FunctionalLibrary{

	@FindBy(xpath="//a[normalize-space()='Our Story']")
	public WebElement ourstory;
	
	@FindBy(xpath="//a[normalize-space()='Terms and Conditions']")
	public WebElement TermsandConditions;
	
	@FindBy(xpath="//a[normalize-space()='Privacy Policy']")
	public WebElement PrivacyPolicy;
	
	
	public WebDriver driver;

	public StaticPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	public void ourstorybutton() throws Exception {
		
		normalwait(5000);
		jsClick(ourstory);
		normalwait(10000);
		takeScreenShot();

	}
	
	public void TermsandConditionsbutton() throws Exception {
		
		normalwait(10000);
		jsClick(TermsandConditions);
		normalwait(20000);
		takeScreenShot();
	}
	
	public void PrivacyPolicybutton() throws Exception {
		
		normalwait(10000);
		jsClick(PrivacyPolicy);
		normalwait(20000);
		takeScreenShot();

	}
}
