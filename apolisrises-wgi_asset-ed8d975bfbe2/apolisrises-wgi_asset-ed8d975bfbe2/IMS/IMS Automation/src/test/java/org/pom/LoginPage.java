package org.pom;


	

	import org.baseclass.Baseclass;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class LoginPage extends Baseclass {

		
		
		@FindBy(xpath = "//input[@placeholder='Username']")
		public WebElement txtusername;
		
		@FindBy(xpath = "//input[@type='password']")
		public WebElement txtpassword;
		
		@FindBy(xpath = "//span[contains(text(),'Login ')]")
		public WebElement btnlogin;
		
		@FindBy(xpath = "//button[@class='mat-focus-indicator form-submit form-field mat-button mat-stroked-button mat-button-base']")
		public WebElement logo;
		
		@FindBy(xpath ="//button[@class='mat-focus-indicator button-red btn-cmn mat-raised-button mat-button-base']")
		public WebElement btnclose;
		
		@FindBy(xpath = "//mat-icon[text()='close']/..")
		public WebElement popupClose;
		

		
		
		
		public LoginPage(WebDriver driver) {

			this.driver = driver;
			PageFactory.initElements(driver, this);

		}
		
		public void verifyLogin() throws Exception {
			
			elementSendKeys(txtusername,"apoliswgiasset@gmail.com");
			elementSendKeys(txtpassword,"Asset2022");
			screenShot();
			elementClick(btnlogin);
			Thread.sleep(5000);
			elementClick(popupClose);
			Thread.sleep(2000);
	}
		
		
		
		
	}


