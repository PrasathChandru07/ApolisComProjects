package org.pom;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BrowserLaunch extends FunctionalLibrary{

//	Chrome browser launch 
	
	public WebDriver driver;

	public BrowserLaunch(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	public void browser() throws Exception {

		browserLaunch("chrome");
		
	}
	
//	Enter the url for ocean skin and vein 
	
	public void url() throws Exception {
		
		launchURL("https://oceanskinandvein.apolis.tech/");
	}
	
	
	
}
