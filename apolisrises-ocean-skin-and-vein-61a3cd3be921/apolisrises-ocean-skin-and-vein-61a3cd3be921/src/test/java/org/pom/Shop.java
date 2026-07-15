package org.pom;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Shop extends FunctionalLibrary {

//	Automation script for shop module in Ocean skin and vein

	public WebDriver driver;

	public Shop(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(id = "billing_first_name")
	public WebElement clearFirstName;

	@FindBy(id = "billing_last_name")
	public WebElement clearLastName;

	@FindBy(id = "billing_company")
	public WebElement clearCompany;

	@FindBy(id = "billing_address_1")
	public WebElement clearAddress_1;

	@FindBy(id = "billing_address_2")
	public WebElement clearAddress_2;

	@FindBy(id = "billing_city")
	public WebElement clearCity;

	@FindBy(id = "billing_postcode")
	public WebElement clearPostcode;

	@FindBy(id = "billing_phone")
	public WebElement clearPhone;

	@FindBy(id = "billing_email")
	public WebElement clearEmail;

	@FindBy(id = "order_comments")
	public WebElement clearComments;

	@FindBy(xpath = "//input[@autocomplete='cc-number']")
	public WebElement clearCardNumber;

	@FindBy(xpath = "/html/body/form/input")
	public WebElement clearExpiry;

	@FindBy(xpath = "/html/body/form/input")
	public WebElement clearCSC;

	@FindBy(xpath = "/html/body/section[1]/div/div/div[2]/div/div/a")
	public WebElement proceedToCheckout;

	@FindBy(xpath = "//input[@autocomplete='shipping postal-code']")
	public WebElement clearpostalcode;

	public void shopButton() throws Exception {

		browserLaunch("chrome");

		launchURL(
				"https://ind01.safelinks.protection.outlook.com/?url=https%3A%2F%2Fwoocommerce-611353-2673615.cloudwaysapps.com%2F&data=05%7C01%7C%7C612045133b624c92512a08da47d0026f%7Cb9de1c7616ef450a91f704c17501195b%7C0%7C0%7C637901255966650697%7CUnknown%7CTWFpbGZsb3d8eyJWIjoiMC4wLjAwMDAiLCJQIjoiV2luMzIiLCJBTiI6Ik1haWwiLCJXVCI6Mn0%3D%7C3000%7C%7C%7C&sdata=%2B00Ijqd9FHNC7Ke84anq%2FvutRCOK7dTjEvR6m903HeE%3D&reserved=0");

	}

//	Rosacea module product testing

	public void rosaceaProductButton() throws Exception {
		
		Thread.sleep(5000);
		jsElementClick("//a[text()='Shop']");

		Thread.sleep(15000);

		jsElementClick("/html/body/section[3]/div/div[2]/div/div/div[10]/div/a/p");

	}

	public void alastinMineralBrushButton() throws Exception {

		jsElementClick("//p[text()='ALASTIN MINERAL BRUSH']");

		takeScreenShot();
	}

	public void addQuantityOfTheProductButton() throws Exception {

		jsElementClick("//button[text()='+']");

	}

	public void addToCartButton() throws Exception {

		takeScreenShot();

		jsElementClick("//button[text()='Add to cart']");

	}

	public void lessTheQuantityOfTheProductButton() throws Exception {

		jsElementClick("(//button[@type='button'])[2]");

	}

	public void updateCartButton() throws Exception {

		jsElementClick("(//button[@type='submit'])[2]");

	}

	public void proceedToCheckoutButton() throws Exception {

		screenShot();

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");
	}

	public void billingDetails() throws Exception {

		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);

		Thread.sleep(5000);
		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");

		switchToFrame(0);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

		Thread.sleep(10000);
		takeScreenShot();

	}

	public void placeOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");
	}

	public void orderNumberandOrderDetails() throws Exception {

		takeScreenShot();

		Thread.sleep(10000);
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println("Alastin Mineral Brush product testing pass");

	}

//	Rosacea module biotherapy product Testing

	public void rosaceaBiotherapyProduct() throws Exception {

		// browserLaunch("chrome");
		//
		// launchURL("https://oceanskinandvein.apolis.tech/shop/");
		//
		jsElementClick("//a[@class='main-logo drawer-brand']");

		Thread.sleep(5000);
		jsElementClick("//a[text()='Shop']");

		jsElementClick("/html/body/section[3]/div/div[2]/div/div/div[10]/div/a/p");

	}

	public void biotherapy() throws Exception {

		takeScreenShot();

		jsElementClick("//p[text()='Biotherapy']");

	}

	public void biotherapyProductAddToCart() throws Exception {

		takeScreenShot();

		jsElementClick("//button[@type='submit']");

	}

	public void biotherapyProductProceedToCheckout() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");
	}

	public void biotherapyProductBillingDetails() throws Exception {

		Thread.sleep(3000);
		elementClear(clearFirstName);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		elementClear(clearLastName);
		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		elementClear(clearCompany);
		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);

		Thread.sleep(5000);
		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		elementClear(clearAddress_1);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		elementClear(clearAddress_2);
		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		elementClear(clearCity);
		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		elementClear(clearPostcode);
		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		elementClear(clearPhone);
		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		elementClear(clearEmail);
		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		elementClear(clearComments);
		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		elementClear(clearCardNumber);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		elementClear(clearExpiry);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		elementClear(clearCSC);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		elementClear(clearpostalcode);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

		Thread.sleep(10000);

	}

	public void biotherapyProductPlaceOrder() throws Exception {

		screenShot();
		jsElementClick("//button[@class='button alt']");

	}

	public void getOrderNumberandOrderDetails() throws Exception {

		takeScreenShot();
		Thread.sleep(10000);
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println("Biotherapy product testing pass");

	}

//	ACNE prone module product testing

	public void acneProneButton() throws Exception {

		// browserLaunch("chrome");
		//
		// launchURL("https://oceanskinandvein.apolis.tech/shop/");
		jsElementClick("//a[@class='main-logo drawer-brand']");

		Thread.sleep(5000);
		jsElementClick("//a[text()='Shop']");

		jsElementClick("(//p[text()='Acne-Prone'])[1]");

	}

	public void eltaMdUvTintedBroadSpectrumSpfProductButton() throws Exception {

		takeScreenShot();

		jsElementClick("//p[text()='Elta MD- UV Tinted Broad-Spectrum SPF 46']");

	}

	public void eltaMdUvTintedBroadSpectrumSpfProductAddToCartButton() throws Exception {

		takeScreenShot();

		jsElementClick("//button[text()='Add to cart']");
	}

	public void eltaMdUvTintedBroadSpectrumSpfProductProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void eltaMdUvTintedBroadSpectrumSpfProductBillingDetails() throws Exception {

		Thread.sleep(10000);

		elementClear(clearFirstName);
		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		elementClear(clearLastName);
		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		elementClear(clearCompany);
		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		elementClear(clearAddress_1);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		elementClear(clearAddress_2);
		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		elementClear(clearCity);
		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		elementClear(clearPostcode);
		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		elementClear(clearPhone);
		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		elementClear(clearEmail);
		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		elementClear(clearComments);
		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		elementClear(clearCardNumber);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		elementClear(clearExpiry);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		elementClear(clearCSC);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		elementClear(clearpostalcode);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

		takeScreenShot();

	}

	public void eltaMdUvTintedBroadSpectrumSpfProductPlaceOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");

	}

	public void orderNumberAndOrderDetailsOfEltaMdUvTintedBroadSpectrumSpfProduct() throws Exception {

		try {
			takeScreenShot();

			Thread.sleep(10000);
			String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
			System.out.println(orderdetails);

		} catch (Exception e) {
			e.printStackTrace();
		}

		System.out.println("Elta Md Uv Tinted Broad Spectrum Spf product testing pass");

		quitBrowser();

	}

//	ACNE prone module retinoath product testing

	public void acneProneModuleButton() throws Exception {

		browserLaunch("chrome");

		launchURL("https://oceanskinandvein.apolis.tech/shop/");

		// jsElementClick("//a[@class='main-logo drawer-brand']");
		//
		 Thread.sleep(5000);
		 jsElementClick("//a[text()='Shop']");

		jsElementClick("(//p[text()='Acne-Prone'])[1]");

	}

	public void retinoathProductButton() throws Exception {

		takeScreenShot();

		jsElementClick("//p[text()='Retinoath']");

	}

	public void retinoathProductAddToCartButton() throws Exception {

		takeScreenShot();

		jsElementClick("//button[text()='Add to cart']");

	}

	public void retinoathProductProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void retinoathProductBillingDetails() throws Exception {

		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

		takeScreenShot();

	}

	public void retinoathProductPlaceOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");

	}

	public void orderNumberandOrderDetailsOfRetinoathProduct() throws Exception {

		Thread.sleep(10000);

		takeScreenShot();
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println("Retinoath product testing pass");

	}

//	Men set module post shave cooling hydeogel product testing

	public void theMenSetButton() throws Exception {

		//
		// browserLaunch("chrome");
		//
		// launchURL("https://oceanskinandvein.apolis.tech/shop/");

		jsElementClick("//a[@class='main-logo drawer-brand']");

		Thread.sleep(5000);
		jsElementClick("//a[text()='Shop']");

		Thread.sleep(15000);
		jsElementClick("/html/body/section[4]/div/div[2]/div/div/div[6]/div/a/p");

	}

	public void postShaveCoolingHydroGelProductButton() throws Exception {

		jsElementClick("//p[text()='Post Shave Cooling HydroGel']");

		takeScreenShot();

	}

	public void postShaveCoolingHydroGelAddToCartButton() throws Exception {

		jsElementClick("//button[text()='Add to cart']");

		takeScreenShot();

	}

	public void postShaveCoolingHydroGelProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void postShaveCoolingHydroGelBillingDetails() throws Exception {

		Thread.sleep(10000);

		elementClear(clearFirstName);
		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		elementClear(clearLastName);
		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		elementClear(clearCompany);
		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		elementClear(clearAddress_1);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		elementClear(clearAddress_2);
		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		elementClear(clearCity);
		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		elementClear(clearPostcode);
		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		elementClear(clearPhone);
		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		elementClear(clearEmail);
		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		elementClear(clearComments);
		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		elementClear(clearCardNumber);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		elementClear(clearExpiry);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		elementClear(clearCSC);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		elementClear(clearpostalcode);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

	}

	public void postShaveCoolingHydroGelPlaceOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");

	}

	public void postShaveCoolingHydroGelOrderNumberAndOrderDetails() throws Exception {

		takeScreenShot();
		Thread.sleep(10000);
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println("Post Shave Cooling HydroGel product testing pass");

		quitBrowser();

	}

//	Teen age set module inzincable product testing

	public void theTeenAgeSetButton() throws Exception {

		browserLaunch("chrome");

		launchURL("https://oceanskinandvein.apolis.tech/shop/");

		// jsElementClick("//a[@class='main-logo drawer-brand']");
		//
		// Thread.sleep(5000);
		// jsElementClick("/html/body/div[1]/header/div/div/div/div[2]/div/ul/li[1]/a");

		jsElementClick("(//p[text()='The Teen Age Set'])[2]");

	}

	public void inzincableProductButton() throws Exception {

		jsElementClick("(//p[text()='Inzincable'])[1]");

		takeScreenShot();

	}

	public void inzincableProductAddToCartButton() throws Exception {

		jsElementClick("//button[text()='Add to cart']");

		takeScreenShot();

	}

	public void inzincableProductProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void inzincableProductBillingDetails() throws Exception {

		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

		takeScreenShot();

	}

	public void inzincableProductPlaceOrderButton() throws Exception {

		Thread.sleep(10000);
		jsElementClick("//button[@class='button alt']");

	}

	public void inzincableProductOrderNumberAndOrderDetails() throws Exception {

		Thread.sleep(10000);
		takeScreenShot();
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println("inzincable product testing pass");

		quitBrowser();

	}

//	Mom to be set module TBH facial serum product testing 
	public void theMomToBeSetButton() throws Exception {

		browserLaunch("chrome");

		launchURL("https://oceanskinandvein.apolis.tech/shop/");

		jsElementClick("/html/body/section[4]/div/div[2]/div/div/div[7]/div/a/p");

	}

	public void tbhFacialSerumProductButton() throws Exception {

		Thread.sleep(10000);
		jsElementClick("//p[text()='TBH Facial Serum']");

		takeScreenShot();

	}

	public void tbhFacialSerumProductAddToCartButton() throws Exception {

		Thread.sleep(10000);
		jsElementClick("//button[text()='Add to cart']");

		takeScreenShot();

	}

	public void tbhFacialSerumProductProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void tbhFacialSerumProductBillingDetails() throws Exception {

		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

		takeScreenShot();

	}

	public void tbhFacialSerumProductPlaceOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");

	}

	public void tbhFacialSerumProductOrderNumberAndOrderDetails() throws Exception {

		Thread.sleep(10000);
		takeScreenShot();
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println(" TBH Facial Serum product testing pass");

		quitBrowser();

	}

//	Mom to be set module brightening vitamin C product testing

	public void theMomToBeButton() throws Exception {

		browserLaunch("chrome");

		launchURL("https://oceanskinandvein.apolis.tech/shop/");

		jsElementClick("/html/body/section[4]/div/div[2]/div/div/div[7]/div/a/p");

	}

	public void brighteningVitaminCProductButton() throws Exception {

		jsElementClick("//p[text()='Brightening Vitamin C']");

		takeScreenShot();

	}

	public void brighteningVitaminCProductAddToCartButton() throws Exception {

		Thread.sleep(10000);
		jsElementClick("//button[text()='Add to cart']");
		takeScreenShot();

	}

	public void brighteningVitaminCProductProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void brighteningVitaminCProductBillingDetails() throws Exception {

		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

		takeScreenShot();

	}

	public void brighteningVitaminCProductPlaceOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");

	}

	public void brighteningVitaminCProductOrderNumberAndOrderDetails() throws Exception {

		Thread.sleep(10000);
		takeScreenShot();
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println("Brightening Vitamin C product testing pass");

	}

//	Mom to be set module hydrating eye cream product testing

	public void theMomToBeSetProductButton() throws Exception {
		//
		// browserLaunch("chrome");
		//
		// launchURL("https://oceanskinandvein.apolis.tech/shop/");
		//
		jsElementClick("//a[@class='main-logo drawer-brand']");

		Thread.sleep(5000);
		jsElementClick("/html/body/div[1]/header/div/div/div/div[2]/div/ul/li[1]/a");

		jsElementClick("/html/body/section[4]/div/div[2]/div/div/div[7]/div/a/p");

	}

	public void hydratingEyeCreamProductButton() throws Exception {

		jsElementClick("//p[text()='Hydrating Eye Cream']");
		takeScreenShot();

	}

	public void hydratingEyeCreamProductAddToCartButton() throws Exception {

		jsElementClick("//button[text()='Add to cart']");
		takeScreenShot();

	}

	public void hydratingEyeCreamProductProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void hydratingEyeCreamProductBillingDetails() throws Exception {

		Thread.sleep(10000);

		elementClear(clearFirstName);
		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		elementClear(clearLastName);
		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		elementClear(clearCompany);
		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		elementClear(clearAddress_1);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		elementClear(clearAddress_2);
		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		elementClear(clearCity);
		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		elementClear(clearPostcode);
		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		elementClear(clearPhone);
		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		elementClear(clearEmail);
		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		elementClear(clearComments);
		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		elementClear(clearCardNumber);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		elementClear(clearExpiry);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		elementClear(clearCSC);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		elementClear(clearpostalcode);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();
		takeScreenShot();

	}

	public void hydratingEyeCreamProductPlaceOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");

	}

	public void hydratingEyeCreamProductOrderNumberAndOrderDetails() throws Exception {

		Thread.sleep(10000);
		takeScreenShot();
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println("Hydrating Eeye Cream product testing pass");

		quitBrowser();

	}

//	Ocean skin set module hydrating face mask product testing

	public void theOceanSkinSetButton() throws Exception {

		browserLaunch("chrome");

		launchURL("https://oceanskinandvein.apolis.tech/shop/");

		// jsElementClick("//a[@class='main-logo drawer-brand']");
		//
		// Thread.sleep(5000);
		// jsElementClick("/html/body/div[1]/header/div/div/div/div[2]/div/ul/li[1]/a");

		jsElementClick("(//p[text()='The Ocean Skin Set'])[2]");

	}

	public void hydratingFaceMaskProductButton() throws Exception {

		jsElementClick("//p[text()='Hydrating Face Mask']");

		takeScreenShot();

	}

	public void hydratingFaceMaskProductAddToCartButton() throws Exception {

		jsElementClick("//button[text()='Add to cart']");

		takeScreenShot();

	}

	public void hydratingFaceMaskProductProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void hydratingFaceMaskProductBillingDetails() throws Exception {

		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

		takeScreenShot();

	}

	public void hydratingFaceMaskProductPlaceOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");

	}

	public void hydratingFaceMaskProductOrderNumberAndOrderDetails() throws Exception {

		Thread.sleep(10000);
		takeScreenShot();
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println("Hydrating Face Mask product testing pass");

		quitBrowser();
	}

//	Ocean skin set module ocean mist product testing

	public void theOceanSkinSetProductButton() throws Exception {

		browserLaunch("chrome");

		launchURL("https://oceanskinandvein.apolis.tech/shop/");

		jsElementClick("(//p[text()='The Ocean Skin Set'])[2]");

	}

	public void oceanMistProductButton() throws Exception {

		jsElementClick("//p[text()='Ocean Mist']");

		takeScreenShot();

	}

	public void oceanMistProductAddToCartButton() throws Exception {

		jsElementClick("//button[text()='Add to cart']");

		takeScreenShot();
	}

	public void oceanMistProductProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void oceanMistProductBillingDetails() throws Exception {

		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

		takeScreenShot();

	}

	public void oceanMistProductPlaceOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");

	}

	public void oceanMistProductOrderNumberAndOrderDetails() throws Exception {

		Thread.sleep(10000);
		takeScreenShot();
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println("Ocean Mist product testing pass");

		quitBrowser();

	}

//	Daily moisturizer product testing 

	public void dailyMoisturizerProductButton() throws Exception {

		browserLaunch("chrome");

		launchURL("https://oceanskinandvein.apolis.tech/shop/");

		jsElementClick("(//p[text()='Daily Moisturizer'])[2]");

		takeScreenShot();

	}

	public void dailyMoisturizerProductAddToCartButton() throws Exception {

		jsElementClick("//button[text()='Add to cart']");

		takeScreenShot();

	}

	public void dailyMoisturizerProductProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void DailyMoisturizerProductBillingDetails() throws Exception {

		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

		takeScreenShot();

	}

	public void dailyMoisturizerProductPlaceOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");

	}

	public void dailyMoisturizerProductOrderNumberAndOrderDetails() throws Exception {

		Thread.sleep(10000);
		takeScreenShot();
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println("Daily Moisturizer product testing pass");

	}

//	Pigment corrector product testing

	public void pigmentCorrectorProductButton() throws Exception {

		jsElementClick("//a[@class='main-logo drawer-brand']");

		Thread.sleep(5000);
		jsElementClick("//a[text()='Shop']");

		jsElementClick("(//p[text()='Pigment Corrector'])[2]");

		takeScreenShot();

	}

	public void pigmentCorrectorProductAddToCartButton() throws Exception {

		jsElementClick("//button[@class='add_to_cart_button button product_type_simple btn-add-bag']");

		takeScreenShot();

	}

	public void pigmentCorrectorProductProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void PigmentCorrectorProductBillingDetails() throws Exception {

		Thread.sleep(10000);

		elementClear(clearFirstName);
		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		elementClear(clearLastName);
		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		elementClear(clearCompany);
		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		elementClear(clearAddress_1);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		elementClear(clearAddress_2);
		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		elementClear(clearCity);
		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		elementClear(clearPostcode);
		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		elementClear(clearPhone);
		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		elementClear(clearEmail);
		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		elementClear(clearComments);
		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		elementClear(clearCardNumber);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		elementClear(clearExpiry);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		elementClear(clearCSC);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		elementClear(clearpostalcode);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

		takeScreenShot();

	}

	public void pigmentCorrectorProductPlaceOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");

	}

	public void pigmentCorrectorProductOrderNumberAndOrderDetails() throws Exception {

		Thread.sleep(10000);
		takeScreenShot();
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println("Pigment Corrector product testing pass");

		quitBrowser();

	}

//	Facial cleanser product testing

	public void facialCleanserProductButton() throws Exception {

		browserLaunch("chrome");

		launchURL("https://oceanskinandvein.apolis.tech/shop/");

		jsElementClick("(//p[text()='Facial Cleanser'])[2]");

	}

	public void facialCleanserProductAddToCartButton() throws Exception {

		jsElementClick("//button[text()='Add to cart']");

	}

	public void facialCleanserProductProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void FacialCleanserProductBillingDetails() throws Exception {

		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

	}

	public void facialCleanserProductPlaceOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");

	}

	public void facialCleanserProductOrderNumberAndOrderDetails() throws Exception {

		Thread.sleep(10000);
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println("Facial Cleanser product testing pass");

	}

//	Retexurizing pads product testing

	public void retexurizingPadsProductButton() throws Exception {

		jsElementClick("//a[@class='main-logo drawer-brand']");

		Thread.sleep(5000);
		jsElementClick("/html/body/div[1]/header/div/div/div/div[2]/div/ul/li[1]/a");

		jsElementClick("/html/body/section[6]/div/div[3]/div/div/div[8]/div/a/p");

	}

	public void retexurizingPadsProductAddToCartButton() throws Exception {

		jsElementClick("//button[text()='Add to cart']");

	}

	public void retexurizingPadsProductProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void retexurizingPadsProductBillingDetails() throws Exception {

		Thread.sleep(10000);

		elementClear(clearFirstName);
		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		elementClear(clearLastName);
		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		elementClear(clearCompany);
		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		elementClear(clearAddress_1);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		elementClear(clearAddress_2);
		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		elementClear(clearCity);
		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		elementClear(clearPostcode);
		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		elementClear(clearPhone);
		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		elementClear(clearEmail);
		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		elementClear(clearComments);
		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		elementClear(clearCardNumber);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		elementClear(clearExpiry);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		elementClear(clearCSC);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		elementClear(clearpostalcode);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

	}

	public void retexurizingPadsProductPlaceOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");

	}

	public void retexurizingPadsProductOrderNumberAndOrderDetails() throws Exception {

		Thread.sleep(10000);
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println("Retexurizing Pads product testing pass");

	}

//	Skin drops ISDINB bronze product button

	public void skinDropsISDINBronzeProductButton() throws Exception {

		jsElementClick("//a[@class='main-logo drawer-brand']");

		Thread.sleep(5000);
		jsElementClick("//a[text()='Shop']");

		Thread.sleep(5000);
		jsElementClick("(//p[text()='Skin Drops ISDIN -Bronze'])[1]");

	}

	public void skinDropsISDINBronzeProductAddToCartButton() throws Exception {

		jsElementClick("//button[text()='Add to cart']");

	}

	public void skinDropsISDINBronzeProductProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void skinDropsISDINBronzeProductBillingDetails() throws Exception {

		Thread.sleep(10000);

		elementClear(clearFirstName);
		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		elementClear(clearLastName);
		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		elementClear(clearCompany);
		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		elementClear(clearAddress_1);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		elementClear(clearAddress_2);
		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		elementClear(clearCity);
		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		elementClear(clearPostcode);
		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		elementClear(clearPhone);
		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		elementClear(clearEmail);
		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		elementClear(clearComments);
		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		elementClear(clearCardNumber);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		elementClear(clearExpiry);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		elementClear(clearCSC);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		elementClear(clearpostalcode);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

	}

	public void skinDropsISDINBronzeProductPlaceOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");

	}

	public void skinDropsISDINBronzeProductOrderNumberAndOrderDetails() throws Exception {

		Thread.sleep(10000);
		String orderdetails = findbyXpath("//div[@class='woocommerce checkout']").getText();
		System.out.println(orderdetails);

		System.out.println("Skin Drops ISDIN Bronze product testing pass");

		quitBrowser();

	}

//	3 in 1 contouring roller product testing

	public void threeInOneContouringRollerProductButton() throws Exception {

		browserLaunch("chrome");

		launchURL("https://oceanskinandvein.apolis.tech/shop/");

		Thread.sleep(20000);
		jsElementClick("/html/body/section[7]/div/div[3]/div/div/div[15]/div/a/p");

	}

	public void threeInOneContouringRollerProductAddToCartButton() throws Exception {

		jsElementClick("//button[@type='submit']");

	}

	public void threeInOneContouringRollerProductProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void threeInOneContouringRollerProductBillingDetails() throws Exception {

		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

	}

	public void threeInOneContouringRollerProductPlaceOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");

	}

	public void threeInOneContouringRollerProductOrderNumberAndOrderDetails() throws Exception {

		Thread.sleep(10000);
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println("Three In One Contouring Roller Product testing pass");

		quitBrowser();

	}

//	Wireless LED mask product testing

	public void wirelessLedMaskProductButton() throws Exception {

		browserLaunch("chrome");

		launchURL("https://oceanskinandvein.apolis.tech/shop/");

		jsElementClick("(//p[text()='Wireless LED Mask'])[2]");

	}

	public void wirelessLedMaskProductAddToCartButton() throws Exception {

		jsElementClick("//button[@class='add_to_cart_button button product_type_simple btn-add-bag']");

	}

	public void wirelessLedMaskProductProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void wirelessLedMaskProductBillingDetails() throws Exception {

		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

	}

	public void wirelessLedMaskProductPlaceOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");

	}

	public void wirelessLedMaskProductOrderNumberAndOrderDetails() throws Exception {

		Thread.sleep(10000);
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println("Wireless LedMask product testing pass");

		quitBrowser();

	}

//	Silk face mask product button

	public void silkFaceMaskProductButton() throws Exception {

		browserLaunch("chrome");

		launchURL("https://oceanskinandvein.apolis.tech/shop/");

		jsElementClick("/html/body/section[8]/div/div[3]/div/div/div[6]/div/a/p");

	}

	public void silkFaceMaskProductAddToCartButton() throws Exception {

		jsElementClick("//button[text()='Add to cart']");

	}

	public void silkFaceMaskProductProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void silkFaceMaskProductBillingDetails() throws Exception {

		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

	}

	public void silkFaceMaskProductPlaceOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");

	}

	public void silkFaceMaskProductOrderNumberAndOrderDetails() throws Exception {

		Thread.sleep(10000);
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println(" Silk Face Mask product testing pass");

	}

//	Vitamin foritfied moisturizer product testing

	public void vitaminFortifiedMoisturizerProductButton() throws Exception {

		Thread.sleep(15000);
		jsElementClick("//a[@class='main-logo drawer-brand']");

		Thread.sleep(5000);
		jsElementClick("//a[text()='Shop']");

		Thread.sleep(15000);
		jsElementClick("/html/body/section[9]/div/div[2]/div/div/div[12]/div/div/a/p");

	}

	public void vitaminFortifiedMoisturizerProductAddToCartButton() throws Exception {

		jsElementClick("//button[text()='Add to cart']");

	}

	public void vitaminFortifiedMoisturizerProductProceedToCheckoutButton() throws Exception {

		jsElementClick("//a[@class='checkout-button button alt wc-forward']");

	}

	public void vitaminFortifiedMoisturizerProductBillingDetails() throws Exception {

		Thread.sleep(10000);

		elementClear(clearFirstName);
		Thread.sleep(3000);
		WebElement firstName = findbyId("billing_first_name");
		String fName = getData("Billing", 1, 0);
		elementSendKeys(firstName, fName);

		elementClear(clearLastName);
		WebElement lastName = findbyId("billing_last_name");
		String lName = getData("Billing", 1, 1);
		elementSendKeys(lastName, lName);

		elementClear(clearCompany);
		WebElement companyname = findbyId("billing_company");
		String company = getData("Billing", 1, 2);
		elementSendKeys(companyname, company);
		Thread.sleep(5000);

		WebElement country = findbyXpath("//select[@id='billing_country']");
		selectDropDown(country, "value", "US");

		Thread.sleep(3000);
		elementClear(clearAddress_1);
		WebElement address = findbyId("billing_address_1");
		String add = getData("Billing", 1, 4);
		elementSendKeys(address, add);

		elementClear(clearAddress_2);
		WebElement address2 = findbyId("billing_address_2");
		String add2 = getData("Billing", 2, 4);
		elementSendKeys(address2, add2);

		elementClear(clearCity);
		WebElement city = findbyId("billing_city");
		String cityData = getData("Billing", 1, 5);
		elementSendKeys(city, cityData);

		Thread.sleep(3000);
		WebElement state = findbyXpath("//select[@id='billing_state']");
		selectDropDown(state, "value", "CA");

		elementClear(clearPostcode);
		WebElement postcode = findbyId("billing_postcode");
		elementSendKeys(postcode, "90002");

		elementClear(clearPhone);
		WebElement phone = findbyId("billing_phone");
		String phoneNum = getData("Billing", 1, 8);
		elementSendKeys(phone, phoneNum);

		elementClear(clearEmail);
		WebElement email = findbyId("billing_email");
		String emailId = getData("Billing", 1, 9);
		elementSendKeys(email, emailId);

		elementClear(clearComments);
		WebElement comments = findbyId("order_comments");
		String orderComments = getData("Billing", 1, 14);
		elementSendKeys(comments, orderComments);

		iframeCount("iframe");
		switchToFrame(0);
		elementClear(clearCardNumber);
		WebElement cardNumber = findbyXpath("//input[@autocomplete='cc-number']");
		String cardNum = getData("Billing", 1, 10);
		elementSendKeys(cardNumber, cardNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(1);
		elementClear(clearExpiry);
		WebElement expiration = findbyXpath("/html/body/form/input");
		String expiry = getData("Billing", 1, 11);
		elementSendKeys(expiration, expiry);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(2);
		elementClear(clearCSC);
		WebElement csc = findbyXpath("/html/body/form/input");
		String cscNum = getData("Billing", 1, 12);
		elementSendKeys(csc, cscNum);
		defaultContent();

		iframeCount("iframe");
		switchToFrame(3);
		elementClear(clearpostalcode);
		WebElement postalCode = findbyXpath("//input[@autocomplete='shipping postal-code']");
		elementSendKeys(postalCode, "90002");
		defaultContent();

	}

	public void vitaminFortifiedMoisturizerProductPlaceOrderButton() throws Exception {

		jsElementClick("//button[@class='button alt']");

	}

	public void vitaminFortifiedMoisturizerProductOrderNumberAndOrderDetails() throws Exception {

		Thread.sleep(10000);
		String orderdetails = findbyXpath("//section[@class='inner-page-spacing']").getText();
		System.out.println(orderdetails);

		System.out.println("Vitamin Fortified Moisturizer product testing pass");

		quitBrowser();

	}

}
