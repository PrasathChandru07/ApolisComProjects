package org.contentValidationPageObject;

import java.time.Duration;

/*
* 
* ParkingRentals.java created on 14-07-2022
* 
* @author ID-0942
* 
*/
import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

public class ParkingRentals extends FunctionalLibrary {

	@FindBy(xpath = "//li[@class='nav-item override']//a[@id='contactus']")
	public WebElement parkingRentals;

	@FindBy(xpath = "//div[@class='col-12 col-sm-12 col-md-6 col-lg-6']//button[text()='Start Here']")
	public WebElement startHere;

	@FindBy(xpath = "//input[@placeholder='First Name']")
	public WebElement FirstName;

	@FindBy(xpath = "//input[@placeholder='Last Name']")
	public WebElement LastName;

	@FindBy(xpath = "//input[@placeholder='Email']")
	public WebElement Email;

	@FindBy(id = "phone")
	public WebElement PhoneNumber;

	@FindBy(xpath = "//ng-select[@placeholder='Select Type']//div[@class='ng-input']")
	public WebElement Type;

	@FindBy(xpath = "//input[@placeholder='Company']")
	public WebElement Company;

	@FindBy(xpath = "//ng-select[@placeholder='Select State']//div[@class='ng-input']")
	public WebElement State;

	@FindBy(xpath = "//input[@placeholder='City']")
	public WebElement City;

	@FindBy(xpath = "//textarea[@placeholder='Garage Address']")
	public WebElement GarageAddress;

	@FindBy(xpath = "//button[text()='Submit']")
	public WebElement Submit;
	
	@FindBy(xpath = "//div[@aria-label='Registered successfully!']")
	public WebElement RegisteredSuccessMsg;
	
	WebDriverWait wait = new WebDriverWait( driver, Duration.ofSeconds(20));

//	public WebDriver driver;

	public ParkingRentals(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void parkingRental() throws Exception {
		/*
		 * 
		 * Register.java created on 12-06-2022
		 * 
		 * @author ID-0942
		 * 
		 * @Parking Rentals
		 */
//		waitUntilElementVisibility(parkingRentals);
		normalwait(15000);
//		jsClick(parkingRentals);

		jsElementClick("//li[@class='nav-item override']//a[@id='contactus']");
		normalwait(15000);
		String ActualParkingrentals = findbyXpath("//h1[text()='Parking Rentals']").getText();
		String ExpectedText = "PARKING RENTALS";
		assertEqual(ActualParkingrentals, ExpectedText, "Expected and Actual has been verified");

	}

	public void Highlightsheadingandbelowparagraphs() throws Exception {
		/*
		 * 
		 * Register.java created on 12-06-2022
		 * 
		 * @author ID-0942
		 * 
		 * @Highlights
		 */
		String Actualjustlistit = findbyXpath("//h3[text()=' Highlights ']").getText();
		String ExpectedText1 = "HIGHLIGHTS";
		assertEqual(Actualjustlistit, ExpectedText1, "Expected and Actual has been verified");
		/*
		 * 
		 * Register.java created on 12-06-2022
		 * 
		 * @author ID-0942
		 * 
		 * @Perk-up your Amenities
		 */
		String ActualAmenities = findbyXpath("//h4[text()=' Perk-up your Amenities ']").getText();
		String ExpectedText2 = "Perk-up your Amenities";
		assertEqual(ActualAmenities, ExpectedText2, "Expected and Actual has been verified");
		/*
		 * 
		 * Register.java created on 12-06-2022
		 * 
		 * @author ID-0942
		 * 
		 * @Perk-up your Amenities
		 */
		String ActualGetready = findbyXpath("//div[@class='content']//p[contains(text(),'Get ready for your wallet')]")
				.getText();
		String ExpectedText3 = "Get ready for your wallet to ring with a twang of profit once you list a commercial parking lot for rent. Roll up your sleeves & upsell other amenities with parking. For example, Car-washing, EV Charging, Uber vouchers, etc.";
		assertEqual(ActualGetready, ExpectedText3, "Expected and Actual has been verified");
		/*
		 * 
		 * Register.java created on 12-06-2022
		 * 
		 * @author ID-0942
		 * 
		 * @Higher ROI per spot
		 */
		String ActualHigherROIperspot = findbyXpath("//h4[text()=' Higher ROI per spot ']").getText();
		String ExpectedText4 = "Higher ROI per spot";
		assertEqual(ActualHigherROIperspot, ExpectedText4, "Expected and Actual has been verified");
		/*
		 * 
		 * Register.java created on 12-06-2022
		 * 
		 * @author ID-0942
		 * 
		 * @Higher ROI per spot
		 */
		String ActualGetyourproperty = findbyXpath("//div[@class='content']//p[contains(text(),'Get your property')]")
				.getText();
		String ExpectedText5 = "Get your property mint money for you while you sit in your home like a boss. Turn your idle space into idea earning space by letting your commercial parking lot for rent. Let your business do the talking!";
		assertEqual(ActualGetyourproperty, ExpectedText5, "Expected and Actual has been verified");
		/*
		 * 
		 * Register.java created on 12-06-2022
		 * 
		 * @author ID-0942
		 * 
		 * @Manage Inventory
		 */
		String ActualManageInventory = findbyXpath("//h4[text()=' Manage Inventory in your dashboard ']").getText();
		String ExpectedText6 = "Manage Inventory in your dashboard";
		assertEqual(ActualManageInventory, ExpectedText6, "Expected and Actual has been verified");

		/*
		 * 
		 * Register.java created on 12-06-2022
		 * 
		 * @author ID-0942
		 * 
		 * @Manage Inventory
		 */
		String Actualmanageyourinventory = findbyXpath("//div[@class='content']//p[contains(text(),'Get to manage ')]")
				.getText();
		String ExpectedText7 = "Get to manage your inventory with an easy to use dashboard and reap dollars out of your parking space rental.";
		assertEqual(Actualmanageyourinventory, ExpectedText7, "Expected and Actual has been verified");

		/*
		 * 
		 * Register.java created on 12-06-2022
		 * 
		 * @author ID-0942
		 * 
		 * @Seamless customer
		 */
		String ActualSeamlesscustomer = findbyXpath("//h4[text()=' Seamless customer experience ']").getText();
		String ExpectedText8 = "Seamless customer experience";
		assertEqual(ActualSeamlesscustomer, ExpectedText8, "Expected and Actual has been verified");

		/*
		 * 
		 * Register.java created on 12-06-2022
		 * 
		 * @author ID-0942
		 * 
		 * @Seamless customer
		 */
		String ActualYoucome = findbyXpath("//div[@class='content']//p[contains(text(),'You come')]").getText();
		String ExpectedText9 = "You come, you see and you conquer your parking space rental by listing it with us. Let ParkRoll become a beehive of monetary transactions to you while you taste success.";
		assertEqual(ActualYoucome, ExpectedText9, "Expected and Actual has been verified");

		/*
		 * 
		 * Register.java created on 12-06-2022
		 * 
		 * @author ID-0942
		 * 
		 * @User Interface
		 */
		String ActualUserInterface = findbyXpath("//h4[text()=' Robust & Easy to use User Interface ']").getText();
		String ExpectedText10 = "Robust & Easy to use User Interface";
		assertEqual(ActualUserInterface, ExpectedText10, "Expected and Actual has been verified");

		/*
		 * 
		 * Register.java created on 12-06-2022
		 * 
		 * @author ID-0942
		 * 
		 * @User Interface
		 */
		String ActualMonitoryourparking = findbyXpath(
				"//div[@class='content']//p[contains(text(),'Monitor your parking')]").getText();
		String ExpectedText11 = "Monitor your parking space rental like a pro. Designed the User Interface to give you a dynamic user experience, leave no stone unturned to upscale your revenue from your property.";
		assertEqual(ActualMonitoryourparking, ExpectedText11, "Expected and Actual has been verified");

		/*
		 * 
		 * Register.java created on 12-06-2022
		 * 
		 * @author ID-0942
		 * 
		 * @Winning Collaboration
		 */
		String ActualWinningCollaboration = findbyXpath("//h4[text()=' Winning Collaboration ']").getText();
		String ExpectedText12 = "Winning Collaboration";
		assertEqual(ActualWinningCollaboration, ExpectedText12, "Expected and Actual has been verified");

		/*
		 * 
		 * Register.java created on 12-06-2022
		 * 
		 * @author ID-0942
		 * 
		 * @Winning Collaboration
		 */
		String ActualTeaming = findbyXpath("//div[@class='content']//p[contains(text(),'Teaming up')]").getText();
		String ExpectedText13 = "Teaming up with us is all the tweak you need to monetize your idle property. Get the predatory competitive edge while listing your car spaces for rent with us.";
		assertEqual(ActualTeaming, ExpectedText13, "Expected and Actual has been verified");

		/*
		 * 
		 * Register.java created on 12-06-2022
		 * 
		 * @author ID-0942
		 * 
		 * @meaningful performance
		 */
		String Actualmeaningfulperformance = findbyXpath("//h4[text()=' Get meaningful performance insights ']")
				.getText();
		String ExpectedText14 = "Get meaningful performance insights";
		assertEqual(Actualmeaningfulperformance, ExpectedText14, "Expected and Actual has been verified");

		/*
		 * 
		 * Register.java created on 12-06-2022
		 * 
		 * @author ID-0942
		 * 
		 * @meaningful performance
		 */
		String ActualBeyourown = findbyXpath("//div[@class='content']//p[contains(text(),'Be your own')]").getText();
		String ExpectedText15 = "Be your own boss of commercial parking lot for rent with deep and meaningful insights delivered at your dashboard. With a sleek UI of ParkRoll, prepare for a roller coaster ride of minting dollars by keeping track of your revenue and performance.";
		assertEqual(ActualBeyourown, ExpectedText15, "Expected and Actual has been verified");
		
		consoleExport("C:\\Users\\Apolis\\eclipse-workspace\\ParkRoll\\Frequently Asked Questions\\Parking Rentals.txt", Actualjustlistit+"\n"+"1. "+ ActualAmenities+"\n"+ActualGetready+"\n"+"2. "+ActualHigherROIperspot +"\n"+ActualGetyourproperty+"\n"+"3. "+ActualManageInventory+"\n"+Actualmanageyourinventory+"\n"+"6. "+ActualSeamlesscustomer+"\n"+ActualYoucome+"\n"+"6. "+ActualUserInterface+"\n"+ActualMonitoryourparking+"\n"+"7. "+ActualWinningCollaboration+"\n"+ActualTeaming+"\n"+"8. "+Actualmeaningfulperformance+"\n"+ActualBeyourown);

	}

	public void startherebutton() throws Exception {
		/*
		 * 
		 * @author ID-0942
		 * 
		 * @Start here
		 */

		normalwait(5000);
		jsClick(startHere);

	}

	public void enter_details() throws Exception {
		/*
		 * 
		 * @author ID-0942
		 * 
		 * @enter_details
		 */
		
		elementSendKeys(FirstName, "Apolis");
		
		elementSendKeys(LastName, "Testing");
		
		elementSendKeys(Email, "Apolistesting@gmail.com");
		
		try {
			
			elementSendKeys(PhoneNumber, "12345678900");
			
		} catch (Exception e) {
			
			System.out.println("phone number not send");
		}
		
		
		try {
			
			Select_DrpDwn(Type, "Independent Seller");
			
		} catch (Exception e) {
			
			System.out.println("typw not enter");
		}
		
		
		
		elementSendKeys(Company, "ApolisRises");
		
		try {
			
			Select_DrpDwn(State, "Arkansas");
			
		} catch (Exception e) {
			
			System.out.println("state not enter");
		}
		
		
		elementSendKeys(City, "Los Angeles");
		
		elementSendKeys(GarageAddress, "4574 Doctors Drive,Los Angeles,CA,90017");
		
		normalwait(5000);
		jsClick(Submit);
		
		

	}
	public void successfulpopup() throws Exception {
		
		wait.until(ExpectedConditions.visibilityOf(RegisteredSuccessMsg));
	    Assert.assertTrue(RegisteredSuccessMsg.isDisplayed());
	    System.out.println("Registered Success Msg Is  Displayed As Expected");
	    normalwait(5000);
	    screenShot();

}

}
