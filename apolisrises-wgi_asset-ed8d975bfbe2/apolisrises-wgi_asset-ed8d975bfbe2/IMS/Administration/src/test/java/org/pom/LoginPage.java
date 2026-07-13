package org.pom;


	

	import org.baseclass.BaseClass;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class LoginPage extends BaseClass {

		
		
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
		

		
		
		@FindBy(xpath = "//body[1]/div[2]/div[2]/div[1]/div[1]/div[1]/a[2]")
		public WebElement preventSubDivision;
		
		@FindBy(xpath = "//body[1]/div[2]/div[2]/div[1]/div[1]/div[1]/a[3]")
		public WebElement preventChecklist;
		
		@FindBy(xpath = "//body[1]/div[2]/div[2]/div[1]/div[1]/div[1]/a[4]")
		public WebElement preventGeneralClean;
		
		@FindBy(xpath = "//div[contains(text(),'Preventive Maintenance Status')]")
		public WebElement statusHeader;
		
		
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


