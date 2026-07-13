package org.contentValidationPageObject;

/*
* 
* HowitworksPageObject.java created on 23-06-2022
* 
* @author ID-0942
* 
*/
import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HowitworksPageObject extends FunctionalLibrary {
	/*
	 * 
	 * Elements
	 * 
	 */
	@FindBy(xpath = "//a[@id='howitworks']")
	public WebElement howItWorks;

	@FindBy(xpath = "//div[@class='col-12 col-sm-12 col-md-12 col-lg-8 col-xl-8 accordion-cls hidexm']//accordion-group[1]//div[1]//div[1]//div[1]//div[1]//button[1]//input[1]")
	public WebElement parkrollWorks;

	@FindBy(xpath = "/html[1]/body[1]/app-root[1]/div[1]/app-layout-web[1]/div[1]/app-how-works-page[1]/div[1]/section[2]/div[1]/div[1]/div[2]/div[1]/accordion[1]/accordion-group[2]/div[1]/div[1]/div[1]/div[1]/button[1]/input[1]")
	public WebElement ReservationMade;

	@FindBy(xpath = "(//div[text()='What is ParkRoll Cancellation Policy?'])[2]")
	public WebElement cancellaitonPolicyQus;

	@FindBy(xpath = "(//div[text()='Do I have to enter and exit at the exact times on the reservation pass?'])[2]")
	public WebElement reservationPassQus;

	@FindBy(xpath = "(//div[text()='How to extend my reservation?'])[2]")
	public WebElement reservationQus;

	@FindBy(xpath = "(//div[text()='Will refund be done for unused days of reservation?'])[2]")
	public WebElement unusedDaysofReservationQus;

	@FindBy(xpath = "(//div[text()='What is a parking pass / reservation pass?'])[2]")
	public WebElement parkingpassQus;

	@FindBy(xpath = "(//div[text()='What if something goes wrong with my reservation?'])[2]")
	public WebElement wrongwithmyreservationQus;

	@FindBy(xpath = "(//div[text()='What do the rate mean?'])[2]")
	public WebElement ratemeanQus;

	@FindBy(xpath = "//div[@class='col-12 col-sm-12 col-md-12 col-lg-8 col-xl-8 accordion-cls hidexm']//accordion-group[10]//div[1]//div[1]//div[1]//div[1]//button[1]//input[1]")
	public WebElement cantIextendQus;

	@FindBy(xpath = "(//div[text()='Can I change the dates/times on my ParkRoll reservation?'])[2]")
	public WebElement ParkRollreservationQus;

	@FindBy(xpath = "(//div[text()='Is my vehicle oversized?'])[2]")
	public WebElement vehicleoversizedQus;

	@FindBy(xpath = "//li[text()=' Pricing ']")
	public WebElement PricingBtn;

	@FindBy(xpath = "(//div[text()='How does pricing work?'])[2]")
	public WebElement PricingWorkQus;

	@FindBy(xpath = "(//div[text()='What is a service fee?'])[2]")
	public WebElement servicefeeQus;

	@FindBy(xpath = "//div[@class='col-12 col-sm-12 col-md-12 col-lg-8 col-xl-8 accordion-cls hidexm']//accordion-group[3]//div[1]//div[1]//div[1]//div[1]//button[1]//input[1]")
	public WebElement additionalfeesQus;

	@FindBy(xpath = "//li[text()=' What is ParkRoll? ']")
	public WebElement WhatisParkingBtn;

	@FindBy(xpath = "(//div[text()='What is ParkRoll?'])[2]")
	public WebElement whatisParkrollQus;

	@FindBy(xpath = "(//div[text()='Why are ParkRoll prices lower than the garages?'])[2]")
	public WebElement ParkRollpricesQus;

	@FindBy(xpath = "(//div[text()='How do I list my parking spot on ParkRoll?'])[2]")
	public WebElement parkingspotQus;

	@FindBy(xpath = "(//div[text()='What cities is ParkRoll in?'])[2]")
	public WebElement citiesisParkRollQus;

	@FindBy(xpath = "(//div[text()='Is ParkRoll liable for vehicle damage or stolen items?'])[2]")
	public WebElement vehicledamageQus;

	@FindBy(xpath = "(//div[text()='Does ParkRoll offer monthly parking?'])[2]")
	public WebElement monthlyparkingQus;

	@FindBy(xpath = "(//div[text()='Does ParkRoll partner with all garages?'])[2]")
	public WebElement ParkRollpartnerQus;

	@FindBy(xpath = "(//div[text()='Does ParkRoll have airport parking?'])[2]")
	public WebElement airportparkingQus;

	@FindBy(xpath = "(//div[text()='ParkRoll user tips and tricks'])[2]")
	public WebElement TipsandTricksQus;

	@FindBy(xpath = "(//div[text()='Do I have to create a ParkRoll account?'])[2]")
	public WebElement ParkRollaccountQus;

	@FindBy(xpath = "(//li[text() = ' Reservations '])")
	public WebElement Reservations;

	@FindBy(xpath = "(//div[text() = 'How far in advance can I reserve parking?'])[2]")
	public WebElement canIreserveparking;

	@FindBy(xpath = "(//div[text() = 'Can I park an RV, van, or bus?'])[2]")
	public WebElement CanIpark;

	@FindBy(xpath = "(//div[text() = 'Is this valet or self-park?'])[2]")
	public WebElement Isthisvalet;

	@FindBy(xpath = "(//div[text() = 'Is that the price for the whole stay?'])[2]")
	public WebElement forthewholestay;

	@FindBy(xpath = "(//div[text() = 'Do I have to reserve online to get this rate?'])[2]")
	public WebElement onlinetogetthisrate;

	@FindBy(xpath = "(//div[text() = 'Is this location safe?'])[2]")
	public WebElement locationsafe;

	@FindBy(xpath = "(//div[text() = 'Can I park overnight?'])[2]")
	public WebElement parkovernight;

	@FindBy(xpath = "(//div[text() = 'What amenities does the garage offer?'])[2]")
	public WebElement garageoffer;

	@FindBy(xpath = "(//li[text() = ' Parking Pass '])")
	public WebElement ParkingPass;

	@FindBy(xpath = "(//div[text() = 'Do I need to print or display the parking pass?'])[2]")
	public WebElement DoIneedtoprint;

	@FindBy(xpath = "(//div[text() = 'Can I transfer my parking pass to a different location?'])[2]")
	public WebElement CanItransfer;

	@FindBy(xpath = "/html/body/app-root/div/app-layout-web/div/app-how-works-page/div/section[2]/div/div/div[2]/div/accordion/accordion-group[3]/div/div[1]/div/div/button")
	public WebElement findmyparkingpass;

	@FindBy(xpath = "(//div[text() = 'How do I cancel the reservation?'])[2]")
	public WebElement cancelthereservation;

	@FindBy(xpath = "(//div[text() = 'How do I add more time to my parking pass?'])[2]")
	public WebElement HowdoIadd;

	@FindBy(xpath = "(//li[text() = ' Accounting/Billing '])")
	public WebElement Accounting;

	@FindBy(xpath = "(//div[text() = 'Can I delete and unsubscribe from my account?'])[2]")
	public WebElement CanIdelete;

	@FindBy(xpath = "(//div[text() = 'Is your site secure?'])[2]")
	public WebElement Isyoursite;

	@FindBy(xpath = "(//div[text() = 'When will my card be charged?'])[2]")
	public WebElement whenwill;

	@FindBy(xpath = "(//div[text() = 'How long does a refund take?'])[2]")
	public WebElement Howlongdoes;

	@FindBy(xpath = "(//div[text() = 'How do I know if my payment went through?'])[2]")
	public WebElement HowdoIknow;

	@FindBy(xpath = "(//div[text() = 'Can I use Apple Pay/Android Pay?'])[2]")
	public WebElement CanIuseApplePay;

	@FindBy(xpath = "(//div[text() = 'Can I sell my parking pass?'])[2]")
	public WebElement myparkingpass;

	@FindBy(xpath = "//li[text()=' Group Reservations ']")
	public WebElement GroupReservation;

	@FindBy(xpath = "(//div[text()='Can I make group/bulk reservations?'])[2]")
	public WebElement bulkreservations;

	@FindBy(xpath = "(//div[text()='Will refund be done for unused spots in Group reservation?'])[2]")
	public WebElement Willrefundbedone;

	@FindBy(xpath = "(//li[text()=' Rent your Parking Space '])")
	public WebElement RentyourParkingSpace;

	@FindBy(xpath = "(//div[text()='How can I rent my Parking Space with ParkRoll?'])[2]")
	public WebElement SpacewithParkRoll;

	@FindBy(xpath = "(//div[text()='What is the process involved in renting the Parking Space?'])[2]")
	public WebElement ParkingSpace;

	String actualFrequently;

	String actualParkRollworks;

	String actualParkRollworksAns;

	String actualReservationMade;

	String actualReservationMadeAns;

	String actualcancellaitonPolicyQus;

	String actualcancellaitonPolicyAns;

	String actualreservationPassQus;

	String actualreservationPassAns;

	String actualreservationQus;

	String actualreservationAns;

	String actualunusedDaysofReservationQus;

	String actualunusedDaysofReservationAns;

	String actualparkingpassQus;

	String actualparkingpassAns;

	String actualwrongwithmyreservationQus;

	String actualwrongwithmyreservationAns;

	String actualratemeanQus;

	String actualratemeanAns;

	String actualcantIextendQus;

	String actualcantIextendAns;

	String actualParkRollreservationQus;

	String actualParkRollreservationAns;

	String actualvehicleoversizedQus;

	String actualvehicleoversizedAns;

	String actualPricingWorkQus;

	String actualPricingWorkAns;

	String actualservicefeeQus;

	String actualservicefeeAns;

	String actualadditionalfeesQus;

	String actualadditionalfeesAns;

	String actualwhatisParkrollQus;

	String actualwhatisParkrollAns;

	String actualParkRollpricesQus;

	String actualParkRollpricesAns;

	String actualparkingspotQus;

	String actualparkingspotAns;

	String actualcitiesisParkRollQus;

	String actualcitiesisParkRollAns;

	String actualvehicledamageQus;

	String actualvehicledamageAns;

	String actualmonthlyparkingQus;

	String actualmonthlyparkingAns;

	String actualParkRollpartnerQus;

	String actualParkRollpartnerAns;

	String actualairportparkingQus;

	String actualairportparkingAns;

	String actualTipsandTricksQus;

	String actualTipsandTricksAns;

	String actualParkRollaccountQus;

	String actualParkRollaccountAns;

	String actualbulkreservationsQus;
	
	String actualbulkreservationsAns;
	
	String actualWillrefundbedoneQus;
	
	String actualWillrefundbedoneAns;
	
	String actualSpacewithParkRollQus;
	
	String actualSpacewithParkRollAns;
	
	String actualParkingSpaceQus;
	
	String actualParkingSpaceAns;
	
	String actualCanIdeleteQus;
	
	String actualCanIdeleteAns;
	
	String actualIsyoursiteQus;
	
	String actualIsyoursiteAns;
	
	String actualwhenwillQus;
	
	String actualwhenwillAns;
	
	String actualHowlongdoesQus;
	
	String actualHowlongdoesAns;
	
	String actualHowdoIknowQus;
	
	String actualHowdoIknowAns;
	
	String actualCanIuseApplePayQus;
	
	String actualCanIuseApplePayAns;
	
	String actualmyparkingpassQus;
	
	String actualmyparkingpassAns;
	
	String actualDoIneedtoprintQus;
	
	String actualDoIneedtoprintAns;
	
	String actualCanItransferQus;
	
	String actualCanItransferAns;
	
	String actualfindmyparkingpassQus;
	
	String actualfindmyparkingpassAns;
	
	String actualcancelthereservationQus;
	
	String actualcancelthereservationAns;
	
	String actualHowdoIaddQus;
	
	String actualHowdoIaddAns;
	
	String actualcanIreserveparkingQus;
	
	String actualcanIreserveparkingAns;
	
	String actualCanIparkQus;
	
	String actualCanIparkAns;
	
	String actualIsthisvaletQus;
	
	String actualIsthisvaletAns;
	
	String actualforthewholestayQus;
	
	String actualforthewholestayAns;
	
	String actualonlinetogetthisrateQus;
	
	String actualonlinetogetthisrateAns;
	
	String actuallocationsafeQus;
	
	String actuallocationsafeAns;
	
	String actualparkovernightQus;
	
	String actualparkovernightAns;
	
	String actualgarageofferQus;
	
	String actualgarageofferAns;

	public WebDriver driver;

	/*
	 * 
	 * Constructor
	 * 
	 */
	public HowitworksPageObject(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void howItWorkBtn() throws Exception {

		Thread.sleep(5000);
		jsClick(howItWorks);

	}

	public void validatefrequencyaskedquestion() {

		actualFrequently = driver.findElement(By.xpath("//h1[normalize-space()='Frequently Asked Questions']"))
				.getText();
		String expectedMessage = "Frequently Asked Questions";
		assertEqual(actualFrequently, expectedMessage, "Actual and expected has been verified");

	}

	public void validatefrequencyaskedquestionFAQ() throws Exception {

		Thread.sleep(3000);
		jsClick(parkrollWorks);

		actualParkRollworks = driver.findElement(By.xpath("(//div[text()='How does ParkRoll works?'])[2]"))
				.getText();
		String expectedMessage = "How does ParkRoll works?";
		assertEqual(actualParkRollworks, expectedMessage, "Actual and expected has been verified");


		actualParkRollworksAns = driver
				.findElement(By.xpath("//accordion-group[@class='panel panel-open']//div[@role='tabpanel']//div[1]"))
				.getText();
		String expectedMessage1 = "ParkRoll is a parking reservation service. We partner with different facilities/properties to provide you with more parking options and better rates. ParkRoll does not own or operate any of these facilities/properties, we do work very closely with the operators we partner with to ensure you have a seamless parking experience every time you park.";
		assertEqual(actualParkRollworksAns, expectedMessage1, "Actual and expected has been verified");
		
		Thread.sleep(3000);
		jsClick(parkrollWorks);

		
		
		Thread.sleep(3000);
		jsClick(ReservationMade);
		
		actualReservationMade = driver
				.findElement(By.xpath("(//div[text()='Reservations made with ParkRoll are assured?'])[2]"))
				.getText();
		String expectedMessage2 = "Reservations made with ParkRoll are assured?";
		assertEqual(actualReservationMade, expectedMessage2, "Actual and expected has been verified");
		
		actualReservationMadeAns = driver
				.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage3 = "Yes! When you book with ParkRoll, we assure you will have a spot to park at the price you paid or your money back. While ParkRoll does not physically hold a specific spot open for each reservation, we work closely with our partners to monitor inventory levels and avoid overbooking.";
		assertEqual(actualReservationMadeAns, expectedMessage3, "Actual and expected has been verified");
		

		
		//		To close reservation ques
		
		Thread.sleep(3000);
		jsClick(ReservationMade);
		
		/*
		 * 
		 * To open Canellation policy qus
		*/
		
		Thread.sleep(3000);
		jsClick(cancellaitonPolicyQus);
		
		actualcancellaitonPolicyQus = driver
				.findElement(By.xpath("(//div[text()='What is ParkRoll Cancellation Policy?'])[2]"))
				.getText();
		String expectedMessage4 = "What is ParkRoll Cancellation Policy?";
		assertEqual(actualcancellaitonPolicyQus, expectedMessage4, "Actual and expected has been verified");
		
		
		
		actualcancellaitonPolicyAns = driver
				.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage5 = "Free cancellation up to the reservation start time. Once the reservation time has started it can’t be canceled or refunded, but if you’re having trouble with it, please contact our customer care at booking@parkroll.com . We’re happy to help you! Note: This is our standard cancelation policy, but in some cases, exceptions may apply. We will communicate where a different policy applies.";
		assertEqual(actualcancellaitonPolicyAns, expectedMessage5, "Actual and expected has been verified");
		
		
		
		/*
		 * 
		 * To close Canellation policy qus
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(cancellaitonPolicyQus);
		
		/*
		 * 
		 * To open reservation pass ans
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(reservationPassQus);
		
		actualreservationPassQus = driver
				.findElement(By.xpath("(//div[text()='Do I have to enter and exit at the exact times on the reservation pass?'])[2]"))
				.getText();
		String expectedMessage6 = "Do I have to enter and exit at the exact times on the reservation pass?";
		assertEqual(actualreservationPassQus, expectedMessage6, "Actual and expected has been verified");
		
		
		
		actualreservationPassAns = driver
				.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage7 = "Like how a hotel reservation works, you can enter at any time after the start time listed on your ParkRoll reservation, and you can depart at any time prior to the end time listed on your reservation. For example, if your reservation goes from 7 am to 6 pm, you can enter any time after 7 am, and must leave any time before 6 pm. Please be aware that any time spent parked outside of your reservation is subject to a ticket, tow, or an additional charge (at the drive-up rate) from the parking facility. You may also be charged for any additional hours or days that were not paid for when you booked your reservation online.";
		assertEqual(actualreservationPassAns, expectedMessage7, "Actual and expected has been verified");
		
		
		/*
		 * 
		 * To close reservation pass ans
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(reservationPassQus);
		
		/*
		 * 
		 * To open reservation qus
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(reservationQus);
		
		actualreservationQus = driver
				.findElement(By.xpath("(//div[text()='How to extend my reservation?'])[2]"))
				.getText();
		String expectedMessage8 = "How to extend my reservation?";
		assertEqual(actualreservationQus, expectedMessage8, "Actual and expected has been verified");
		
		
		
		actualreservationAns = driver
				.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage9 = "If your stay extends beyond your reservation dates and times, you are requested to “Extend Parking” in parkroll.com or you may be charged for any additional hours or days that were not paid for when you booked your reservation online.";
		assertEqual(actualreservationAns, expectedMessage9, "Actual and expected has been verified");
		

		/*
		 * 
		 * To close reservation qus
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(reservationQus);
		
		/*
		 * 
		 * To open reservation qus
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(unusedDaysofReservationQus);
		
		actualunusedDaysofReservationQus = driver
				.findElement(By.xpath("(//div[text()='Will refund be done for unused days of reservation?'])[2]"))
				.getText();
		String expectedMessage10 = "Will refund be done for unused days of reservation?";
		assertEqual(actualunusedDaysofReservationQus, expectedMessage10, "Actual and expected has been verified");
		
		
		
		actualunusedDaysofReservationAns = driver
				.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage11 = "No refund will be issued for any overpayment for days not used. Cancellation covers the entire length of stay based on your chosen departure and return dates and times.";
		assertEqual(actualunusedDaysofReservationAns, expectedMessage11, "Actual and expected has been verified");
		

		/*
		 * 
		 * To close reservation qus
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(unusedDaysofReservationQus);
		
		/*
		 * 
		 * To open parking pass qus
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(parkingpassQus);
		
		actualparkingpassQus = driver
				.findElement(By.xpath("(//div[text()='What is a parking pass / reservation pass?'])[2]"))
				.getText();
		String expectedMessage12 = "What is a parking pass / reservation pass?";
		assertEqual(actualparkingpassQus, expectedMessage12, "Actual and expected has been verified");
		
		
		
		actualparkingpassAns = driver
				.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage13 = "Any time you make a reservation with ParkRoll, we send you a parking pass to the email address and phone number you provide. Your parking pass serves as your access pass to the facility, and it will have all the information you need for a smooth parking experience: date and time of reservation and parking instructions if any.";
		assertEqual(actualparkingpassAns, expectedMessage13, "Actual and expected has been verified");
		

		/*
		 * 
		 * To close parking pass qus
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(parkingpassQus);
		
		/*
		 * 
		 * To open wrong with my reservation qus
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(wrongwithmyreservationQus);
		
		actualwrongwithmyreservationQus = driver
				.findElement(By.xpath("(//div[text()='What if something goes wrong with my reservation?'])[2]"))
				.getText();
		String expectedMessage14 = "What if something goes wrong with my reservation?";
		assertEqual(actualwrongwithmyreservationQus, expectedMessage14, "Actual and expected has been verified");
		
		
		
		actualwrongwithmyreservationAns = driver
				.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage15 = "Having some trouble? Please reach out to support@parkroll.com for a prompt resolution. Note – If you have already made a reservation, please have the Reservation ID (sent via confirmation email) to help us quickly find your information.";
		assertEqual(actualwrongwithmyreservationAns, expectedMessage15, "Actual and expected has been verified");
		

		/*
		 * 
		 * To close wrong with my reservation qus
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(wrongwithmyreservationQus);
		
		/*
		 * 
		 * To open rate mean qus
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(ratemeanQus);
		
		actualratemeanQus = driver
				.findElement(By.xpath("(//div[text()='What do the rate mean?'])[2]"))
				.getText();
		String expectedMessage16 = "What do the rate mean?";
		assertEqual(actualratemeanQus, expectedMessage16, "Actual and expected has been verified");
		
		
		
		actualratemeanAns = driver
				.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage17 = "For a proper rate estimate, update your search by adjusting the date and times and you will be able to compare the cost of your reservation at various locations within a mile radius, (you can expand your radius to see more options).";
		assertEqual(actualratemeanAns, expectedMessage17, "Actual and expected has been verified");
		

		/*
		 * 
		 * To close rate mean qus
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(ratemeanQus);
		
		/*
		 * 
		 * To open can't I extend qus
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(cantIextendQus);
		
		actualcantIextendQus = driver
				.findElement(By.xpath("/html/body/app-root/div/app-layout-web/div/app-how-works-page/div/section[2]/div/div/div[2]/div/accordion/accordion-group[10]/div/div[1]/div/div/button/div"))
				.getText();
		String expectedMessage18 = "Why can't I extend my reservation?";
		assertEqual(actualcantIextendQus, expectedMessage18, "Actual and expected has been verified");
		
		
		
		actualcantIextendAns = driver
				.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage19 = "There are a few reasons why you may have trouble extending a reservation. If the spot is sold out the garage cannot accept extensions, unfortunately, an extension isn’t possible. You can always reach out us at support@parkroll.com";
		assertEqual(actualcantIextendAns, expectedMessage19, "Actual and expected has been verified");
		

		/*
		 * 
		 * To close can't I extend qus
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(cantIextendQus);
		
		/*
		 * 
		 * To open ParkRoll reservation qus
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(ParkRollreservationQus);
		
		actualParkRollreservationQus = driver
				.findElement(By.xpath("(//div[text()='Can I change the dates/times on my ParkRoll reservation?'])[2]"))
				.getText();
		String expectedMessage20 = "Can I change the dates/times on my ParkRoll reservation?";
		assertEqual(actualParkRollreservationQus, expectedMessage20, "Actual and expected has been verified");
		
		
		
		actualParkRollreservationAns = driver
				.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage21 = "Your reservation covers the entire length of stay based on your chosen departure and return dates and times. If your travel itinerary changes, please contact support@parkroll.com for assistance. We are happy to help you!";
		assertEqual(actualParkRollreservationAns, expectedMessage21, "Actual and expected has been verified");
		

		/*
		 * 
		 * To close ParkRoll reservation qus
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(ParkRollreservationQus);
		
		/*
		 * 
		 * To open vehicle oversized qus
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(vehicleoversizedQus);
		
		actualvehicleoversizedQus = driver
				.findElement(By.xpath("(//div[text()='Is my vehicle oversized?'])[2]"))
				.getText();
		String expectedMessage22 = "Is my vehicle oversized?";
		assertEqual(actualvehicleoversizedQus, expectedMessage22, "Actual and expected has been verified");
		
		
		
		actualvehicleoversizedAns = driver
				.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage23 = "Below is a guide to what types of vehicles are generally considered Oversized, or Specialty Oversize vehicles. Note: Oversized vehicle may be charged an additional fee. Users have the option to pay oversize fees through ParkRoll for some garages. For others, this fee is assessed and paid upon arrival and determined by the on-site staff. Though there is some variation between garages, ParkRoll defines oversized vehicles as any vehicle 65″ to 75″ tall and over 181″ long, or any vehicle taller than 75″ regardless of length. ParkRoll is intended for personal vehicles only and cannot guarantee reservations for commercial vehicles or large oversized vehicles. Large, oversized vehicles include but are not limited to, cargo vans, passenger vans, large trucks, rental moving trucks of any size. Standard-Size Vehicles include but are not limited to: 2-door cars (Honda Civic) 4 door sedans (BMW 7-series) Oversized Vehicles include but are not limited to: SUVs (Ford Explorer | Any Jeep) Minivans (Honda Odyssey)";
		assertEqual(actualvehicleoversizedAns, expectedMessage23, "Actual and expected has been verified");
		

		/*
		 * 
		 * To close vehicle oversized qus
		 * 
		*/
		
		Thread.sleep(3000);
		jsClick(vehicleoversizedQus);
		
//		consoleExport("C:\\Users\\Apolis\\eclipse-workspace\\ParkRoll\\Frequently Asked Questions\\Parking Rentals.txt",actualFrequently + '\n'+"1. " + actualParkRollworks+ '\n'+actualParkRollworksAns+ '\n'+"2. " + actualReservationMade+'\n'+actualReservationMadeAns+'\n'+"3. "+ actualcancellaitonPolicyQus+'\n'+actualcancellaitonPolicyAns+'\n'+"4. "+actualreservationPassQus+'\n'+actualreservationPassAns+'\n'+"5. "+actualreservationQus+'\n'+actualreservationAns+'\n'+"6. " + actualunusedDaysofReservationQus+'\n'+actualunusedDaysofReservationAns+'\n'+"7. " +actualparkingpassQus+'\n'+actualparkingpassAns+'\n'+"8. " + actualwrongwithmyreservationQus+'\n'+actualwrongwithmyreservationAns+'\n'+"9. " +actualratemeanQus+'\n'+actualratemeanAns+'\n'+"10. " +actualcantIextendQus+'\n'+actualcantIextendAns+'\n'+"11. " +actualParkRollreservationQus+'\n'+actualParkRollreservationAns+'\n'+"12. "+actualvehicleoversizedQus+'\n'+actualvehicleoversizedAns);

		

	}

	public void validatePricing() throws Exception {

		Thread.sleep(3000);
		jsClick(PricingBtn);

		/*
		 * 
		 * To open Pricing Work qus
		 */

		Thread.sleep(3000);
		jsClick(PricingWorkQus);

		actualPricingWorkQus = driver.findElement(By.xpath("(//div[text()='How does pricing work?'])[2]")).getText();
		String expectedMessage4 = "How does pricing work?";
		assertEqual(actualPricingWorkQus, expectedMessage4, "Actual and expected has been verified");

		actualPricingWorkAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage5 = "Pricing in the ParkRoll marketplace is set by our parking partners. When you search for parking in parkroll.com, we’ll show you the prices based on your length of stay, location, the reservation dates, and times.";
		assertEqual(actualPricingWorkAns, expectedMessage5, "Actual and expected has been verified");

		/*
		 * 
		 * To close Pricing Work qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(PricingWorkQus);

		/*
		 * 
		 * To open service fee qus
		 */

		Thread.sleep(3000);
		jsClick(servicefeeQus);

		actualservicefeeQus = driver.findElement(By.xpath("(//div[text()='What is a service fee?'])[2]")).getText();
		String expectedMessage6 = "What is a service fee?";
		assertEqual(actualservicefeeQus, expectedMessage6, "Actual and expected has been verified");

		actualservicefeeAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage7 = "A service fee is added to each transaction on a per-reservation basis. The service fee helps us invest in new features and services and allows ParkRoll to cover the costs of operating our platform while providing industry-leading customer support, processing and fulfillment services, and ongoing operation and maintenance.";
		assertEqual(actualservicefeeAns, expectedMessage7, "Actual and expected has been verified");

		/*
		 * 
		 * To close service fee qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(servicefeeQus);

		/*
		 * 
		 * To open additional fees qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(additionalfeesQus);

		actualadditionalfeesQus = driver.findElement(By.xpath(
				"/html/body/app-root/div/app-layout-web/div/app-how-works-page/div/section[2]/div/div/div[2]/div/accordion/accordion-group[3]/div/div[1]/div/div/button/div"))
				.getText();
		String expectedMessage8 = "What are the \"additional fees\" charged for airport parking?";
		assertEqual(actualadditionalfeesQus, expectedMessage8, "Actual and expected has been verified");

		actualadditionalfeesAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage9 = "This amount covers fees charged by the facility operator for costs such as airport charges, facility fees, and additional operator expenses, as estimated by ParkRoll.";
		assertEqual(actualadditionalfeesAns, expectedMessage9, "Actual and expected has been verified");

		/*
		 * 
		 * To close additional fees qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(additionalfeesQus);

//		consoleExportupdate("1. " +actualPricingWorkQus+"\n" + actualPricingWorkAns+"\n"+"2. " +actualservicefeeQus+"\n"+actualservicefeeAns+"\n"+"3. " +actualadditionalfeesQus+"\n"+actualadditionalfeesAns);

//		consoleExport("C:\\Users\\Apolis\\eclipse-workspace\\ParkRoll\\Frequently Asked Questions\\Pricing.txt","1. " +actualPricingWorkQus+"\n" + actualPricingWorkAns+"\n"+"2. " +actualservicefeeQus+"\n"+actualservicefeeAns+"\n"+"3. " +actualadditionalfeesQus+"\n"+actualadditionalfeesAns);

	}

	public void validateWhatisParkRoll() throws Exception {

		Thread.sleep(3000);
		jsClick(WhatisParkingBtn);

		/*
		 * 
		 * To open additional fees qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(whatisParkrollQus);

		actualwhatisParkrollQus = driver.findElement(By.xpath("(//div[text()='What is ParkRoll?'])[2]")).getText();
		String expectedMessage8 = "What is ParkRoll?";
		assertEqual(actualwhatisParkrollQus, expectedMessage8,
				"What is ParkRoll? Actual and expected has been verified");

		actualwhatisParkrollAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage9 = "ParkRoll is a parking reservation service. We partner with garages throughout the US to provide you with a guaranteed parking reservation at a discounted price. To use ParkRoll, search for parkroll.com before you arrive, choose the spot that works the best for you, and book the spot. ParkRoll assures the best parking spot reserved for you!";
		assertEqual(actualwhatisParkrollAns, expectedMessage9,
				"ParkRoll is a parking reservation service Actual and expected has been verified");

		/*
		 * 
		 * To close additional fees qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(whatisParkrollQus);

		/*
		 * 
		 * To open ParkRoll prices qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(ParkRollpricesQus);

		actualParkRollpricesQus = driver
				.findElement(By.xpath("(//div[text()='Why are ParkRoll prices lower than the garages?'])[2]"))
				.getText();
		String expectedMessage10 = "Why are ParkRoll prices lower than the garages?";
		assertEqual(actualParkRollpricesQus, expectedMessage10,
				"Why are ParkRoll prices lower than the garages? Actual and expected has been verified");

		actualParkRollpricesAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage11 = "We work with owners and operators to help sell unused inventory, as well as point parkers toward spots they might not know about. In exchange, we get to offer the spots at a discount and pass the savings onto you!";
		assertEqual(actualParkRollpricesAns, expectedMessage11, "Actual and expected has been verified");

		/*
		 * 
		 * To close ParkRoll prices qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(ParkRollpricesQus);

		/*
		 * 
		 * To open parking spot qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(parkingspotQus);

		actualparkingspotQus = driver
				.findElement(By.xpath("(//div[text()='How do I list my parking spot on ParkRoll?'])[2]")).getText();
		String expectedMessage12 = "How do I list my parking spot on ParkRoll?";
		assertEqual(actualparkingspotQus, expectedMessage12,
				"How do I list my parking spot on ParkRoll? Actual and expected has been verified");

		actualparkingspotAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage13 = "We’re always happy to help you get your spot listed on ParkRoll. You can list your spot with us here (https://www.parkroll.com/parking-rentals). After submitting your information, our ParkRoll admin who oversees the location will reach out to you to finalize details. The space is still in your control. You get to set the prices and available spots, and you will have a dedicated ParkRoll admin to help you work out the details and be your point of contact with ParkRoll.";
		assertEqual(actualparkingspotAns, expectedMessage13, "Actual and expected has been verified");

		/*
		 * 
		 * To close parking spot qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(parkingspotQus);

		/*
		 * 
		 * To open cities is ParkRoll qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(citiesisParkRollQus);

		actualcitiesisParkRollQus = driver.findElement(By.xpath("(//div[text()='What cities is ParkRoll in?'])[2]"))
				.getText();
		String expectedMessage14 = "What cities is ParkRoll in?";
		assertEqual(actualcitiesisParkRollQus, expectedMessage14,
				"What cities is ParkRoll in? Actual and expected has been verified");

		actualcitiesisParkRollAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage15 = "ParkRoll can be found in US";
		assertEqual(actualcitiesisParkRollAns, expectedMessage15,
				"ParkRoll can be found in US Actual and expected has been verified");

		/*
		 * 
		 * To close cities is ParkRoll qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(citiesisParkRollQus);

		/*
		 * 
		 * To open vehicle damage qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(vehicledamageQus);

		actualvehicledamageQus = driver
				.findElement(By.xpath("(//div[text()='Is ParkRoll liable for vehicle damage or stolen items?'])[2]"))
				.getText();
		String expectedMessage16 = "Is ParkRoll liable for vehicle damage or stolen items?";
		assertEqual(actualvehicledamageQus, expectedMessage16,
				"Is ParkRoll liable for vehicle damage or stolen items? Actual and expected has been verified");

		actualvehicledamageAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage17 = "ParkRoll does not own or manage the garages we partner with, ParkRoll is not responsible for theft, damage to your vehicle, or personal property. Just like any other time you park, please keep your vehicle locked and do not leave valuables in your car when you have a ParkRoll reservation.";
		assertEqual(actualvehicledamageAns, expectedMessage17,
				"ParkRoll does not own or manage the garages  Actual and expected has been verified");

		/*
		 * 
		 * To close vehicle damage qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(vehicledamageQus);

		/*
		 * 
		 * To open monthly parking qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(monthlyparkingQus);

		actualmonthlyparkingQus = driver
				.findElement(By.xpath("(//div[text()='Does ParkRoll offer monthly parking?'])[2]")).getText();
		String expectedMessage18 = "Does ParkRoll offer monthly parking?";
		assertEqual(actualmonthlyparkingQus, expectedMessage18,
				"Does ParkRoll offer monthly parking? Actual and expected has been verified");

		actualmonthlyparkingAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage19 = "Yes! Simply click on the “monthly” tab on the website and monthly parking options will populate when you search.";
		assertEqual(actualmonthlyparkingAns, expectedMessage19,
				"Yes! Simply click on the “monthly” tab   Actual and expected has been verified");

		/*
		 * 
		 * To close monthly parking qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(monthlyparkingQus);

		/*
		 * 
		 * To open ParkRoll partner qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(ParkRollpartnerQus);

		actualParkRollpartnerQus = driver
				.findElement(By.xpath("(//div[text()='Does ParkRoll partner with all garages?'])[2]")).getText();
		String expectedMessage20 = "Does ParkRoll partner with all garages?";
		assertEqual(actualParkRollpartnerQus, expectedMessage20,
				"Does ParkRoll partner with all garages? Actual and expected has been verified");

		actualParkRollpartnerAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage21 = "ParkRoll doesn’t partner with every garage, we are consistently looking to expand to be able to offer more parking in more places.";
		assertEqual(actualParkRollpartnerAns, expectedMessage21,
				"ParkRoll doesn’t partner with every garage   Actual and expected has been verified");

		/*
		 * 
		 * To close ParkRoll partner qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(ParkRollpartnerQus);

		/*
		 * 
		 * To open airport parking qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(airportparkingQus);

		actualairportparkingQus = driver
				.findElement(By.xpath("(//div[text()='Does ParkRoll have airport parking?'])[2]")).getText();
		String expectedMessage22 = "Does ParkRoll have airport parking?";
		assertEqual(actualairportparkingQus, expectedMessage22,
				"Does ParkRoll have airport parking? Actual and expected has been verified");

		actualairportparkingAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage23 = "ParkRoll doesn’t offer parking directly at airports, we do partner with locations near several major airports nationwide.";
		assertEqual(actualairportparkingAns, expectedMessage23,
				"ParkRoll doesn’t offer parking directly   Actual and expected has been verified");

		/*
		 * 
		 * To close airport parking qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(airportparkingQus);

		/*
		 * 
		 * To open tips and tricks qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(TipsandTricksQus);

		actualTipsandTricksQus = driver.findElement(By.xpath("(//div[text()='ParkRoll user tips and tricks'])[2]"))
				.getText();
		String expectedMessage24 = "ParkRoll user tips and tricks";
		assertEqual(actualTipsandTricksQus, expectedMessage24,
				"ParkRoll user tips and tricks Actual and expected has been verified");

		actualTipsandTricksAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage25 = "Set the location and confirm your dates and times – We list the parking spots, its distance and give you an estimated time frame and rate for the parking spots. Set the times you need based on the earliest you plan on arriving and the latest you intend on staying. It is important to note that, like a hotel, you cannot enter a facility before your reservation begins, and you also need to leave before your pass expires Search for parking options, services, and Amenities – You can filter the garages that offer features such as covered parking, valet, etc. Checkout – When you are ready for checkout, make sure to double-check your dates and times, and update any important information like email address, phone number. Once you confirm your purchase, we will process your payment and send you a parking pass, which will provide you with instructions to access your parking spot.";
		assertEqual(actualTipsandTricksAns, expectedMessage25,
				"Set the location and confirm    Actual and expected has been verified");

		/*
		 * 
		 * To close tips and tricks qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(TipsandTricksQus);

		/*
		 * 
		 * To open ParkRoll account qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(ParkRollaccountQus);

		actualParkRollaccountQus = driver
				.findElement(By.xpath("(//div[text()='Do I have to create a ParkRoll account?'])[2]")).getText();
		String expectedMessage26 = "Do I have to create a ParkRoll account?";
		assertEqual(actualParkRollaccountQus, expectedMessage26,
				"Do I have to create a ParkRoll account?s Actual and expected has been verified");

		actualParkRollaccountAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage27 = "Nope! You can purchase through ParkRoll as a guest each time. All we’ll need from you when you book is an email address and phone number, so we can send your parking pass to you, and your payment information so that you can purchase the spot.";
		assertEqual(actualParkRollaccountAns, expectedMessage27,
				"Set the location and confirm    Actual and expected has been verified");

		/*
		 * 
		 * To close ParkRoll account qus
		 * 
		 */

		Thread.sleep(3000);
		jsClick(ParkRollaccountQus);

//		consoleExport("C:\\Users\\Apolis\\eclipse-workspace\\ParkRoll\\Frequently Asked Questions\\What is Parkroll.txt","1. " +actualwhatisParkrollQus+"\n" +actualwhatisParkrollAns+"\n" +"2. " +actualParkRollpricesQus+"\n" +actualParkRollpricesAns+"\n" +"3. " +actualparkingspotQus+"\n" +actualparkingspotAns+"\n" +"4. " +actualcitiesisParkRollQus+"\n" +actualcitiesisParkRollAns+"\n" +"5. " +actualvehicledamageQus+"\n" +actualvehicledamageAns+"\n" +"6. " +actualmonthlyparkingQus+"\n" +actualmonthlyparkingAns+"\n" +"7. " +actualParkRollpartnerQus+"\n" +actualParkRollpartnerAns+"\n" +"8. " +actualairportparkingQus+"\n" +actualairportparkingAns+"\n" +"9. " +actualTipsandTricksQus+"\n" +actualTipsandTricksAns+"\n" +"10. " +actualParkRollaccountQus+"\n" +actualParkRollaccountAns);

	}

	public void validateReservations() throws Exception {

		Thread.sleep(3000);
		jsClick(Reservations);

		Thread.sleep(3000);
		jsClick(canIreserveparking);

		actualcanIreserveparkingQus = driver
				.findElement(By.xpath("(//div[text() = 'How far in advance can I reserve parking?'])[2]")).getText();
		String expectedMessage34 = "How far in advance can I reserve parking?";
		assertEqual(actualcanIreserveparkingQus, expectedMessage34, "How far in advance can I reserve parking?");

		actualcanIreserveparkingAns = driver
				.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div")).getText();
		String expectedMessage35 = "You can reserve anywhere from minutes in advance, to months in advance; you just need to purchase a reservation before you enter the garage.";
		assertEqual(actualcanIreserveparkingAns, expectedMessage35,
				"You can reserve anywhere from minutes in advance,");

		Thread.sleep(3000);
		jsClick(canIreserveparking);

		Thread.sleep(3000);
		jsClick(CanIpark);

		actualCanIparkQus = driver.findElement(By.xpath("(//div[text() = 'Can I park an RV, van, or bus?'])[2]"))
				.getText();
		String expectedMessage36 = "Can I park an RV, van, or bus?";
		assertEqual(actualCanIparkQus, expectedMessage36, "Can I park an RV, van, or bus?");

		actualCanIparkAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage37 = "We do not specialize in oversize vehicle parking; we do have some spots that can park larger trucks and vans. For any assistance, please reach out to us at support@parkroll.com";
		assertEqual(actualCanIparkAns, expectedMessage37,
				"We do not specialize in oversize vehicle parking; we do have some spots that can park larger trucks and vans.");

		Thread.sleep(3000);
		jsClick(CanIpark);

		Thread.sleep(3000);
		jsClick(Isthisvalet);

		actualIsthisvaletQus = driver.findElement(By.xpath("(//div[text() = 'Is this valet or self-park?'])[2]"))
				.getText();
		String expectedMessage38 = "Is this valet or self-park?";
		assertEqual(actualIsthisvaletQus, expectedMessage38, "Is this valet or self-park?");

		actualIsthisvaletAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage39 = "ParkRoll partners with different facilities which offers covered self-park, uncovered self-park, covered valet park, and uncovered valet park. You can always filter the garages that offer the type of parking you need. Also, you can check the offerings in each garage on click of the property title listed.";
		assertEqual(actualIsthisvaletAns, expectedMessage39,
				"ParkRoll partners with different facilities which offers covered self-park,");

		Thread.sleep(3000);
		jsClick(Isthisvalet);

		Thread.sleep(3000);
		jsClick(forthewholestay);

		actualforthewholestayQus = driver
				.findElement(By.xpath("(//div[text() = 'Is that the price for the whole stay?'])[2]")).getText();
		String expectedMessage40 = "Is that the price for the whole stay?";
		assertEqual(actualforthewholestayQus, expectedMessage40, "Is that the price for the whole stay?");

		actualforthewholestayAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage41 = "Yes! ParkRoll displays the price for the whole stay in check-out page based on the chosen date and times and services. ParkRoll always accepts the pre-payment for all the reservations made.";
		assertEqual(actualforthewholestayAns, expectedMessage41,
				"Yes! ParkRoll displays the price for the whole stay in check-out page");

		Thread.sleep(3000);
		jsClick(forthewholestay);


		Thread.sleep(3000);
		jsClick(onlinetogetthisrate);

		actualonlinetogetthisrateQus = driver
				.findElement(By.xpath("(//div[text() = 'Do I have to reserve online to get this rate?'])[2]"))
				.getText();
		String expectedMessage44 = "Do I have to reserve online to get this rate?";
		assertEqual(actualonlinetogetthisrateQus, expectedMessage44, "Do I have to reserve online to get this rate?");

		actualonlinetogetthisrateAns = driver
				.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div")).getText();
		String expectedMessage45 = "Yes! ParkRoll offer discounts on the drive-up rates at most of the locations we partner with as we work with owners and operators to help sell unused inventory, in exchange, we get to offer the spots at a discount and pass the savings onto you!";
		assertEqual(actualonlinetogetthisrateAns, expectedMessage45,
				"Yes! ParkRoll offer discounts on the drive-up rates");

		Thread.sleep(3000);
		jsClick(onlinetogetthisrate);

		Thread.sleep(3000);
		jsClick(locationsafe);

		actuallocationsafeQus = driver.findElement(By.xpath("(//div[text() = 'Is this location safe?'])[2]")).getText();
		String expectedMessage46 = "Is this location safe?";
		assertEqual(actuallocationsafeQus, expectedMessage46, "Is this location safe?");

		actuallocationsafeAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage47 = "Your safety is our top priority! We strive to offer you the very best parking locations. We provide several pictures and important details for each of our spots. This allows you to review your spot before you book! If you do not feel comfortable, please reach out to us at support@parkroll.com. We are here to help!";
		assertEqual(actuallocationsafeAns, expectedMessage47, "Your safety is our top priority!");

		Thread.sleep(3000);
		jsClick(locationsafe);

		Thread.sleep(3000);
		jsClick(parkovernight);

		actualparkovernightQus = driver.findElement(By.xpath("(//div[text() = 'Can I park overnight?'])[2]")).getText();
		String expectedMessage48 = "Can I park overnight?";
		assertEqual(actualparkovernightQus, expectedMessage48, "Can I park overnight?");

		actualparkovernightAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage49 = "We offer overnight parking. When searching, change the dates/times to the overnight period during which you plan on parking. All garages that allow overnight parking will show up and you can book right from our website.";
		assertEqual(actualparkovernightAns, expectedMessage49, "We offer overnight parking");

		Thread.sleep(3000);
		jsClick(parkovernight);

		Thread.sleep(3000);
		jsClick(garageoffer);

		actualgarageofferQus = driver
				.findElement(By.xpath("(//div[text() = 'What amenities does the garage offer?'])[2]")).getText();
		String expectedMessage50 = "What amenities does the garage offer?";
		assertEqual(actualgarageofferQus, expectedMessage50, "What amenities does the garage offer?");

		actualgarageofferAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage51 = "We offer spots with a wide variety of amenities. You can find covered or uncovered parking, valet or self-park, spots that provide handicap or EV charging, spots that allow you to go in and out of the facility during your reservation, and more! To find the spot that best works for you, take a look at the filtering section on our website. You can filter spots for whichever amenity you need.";
		assertEqual(actualgarageofferAns, expectedMessage51, "We offer spots with a wide variety of amenities.");

		Thread.sleep(3000);
		jsClick(garageoffer);
		
//		consoleExport("C:\\Users\\Apolis\\eclipse-workspace\\ParkRoll\\Frequently Asked Questions\\Reservations.txt","1. "+actualcanIreserveparkingQus+"\n" +actualcanIreserveparkingAns+"\n" +"2. "+actualCanIparkQus+"\n" +actualCanIparkAns+"\n" +"3. "+actualIsthisvaletQus+"\n" +actualIsthisvaletAns+"\n" +"4. "+actualforthewholestayQus+"\n" +actualforthewholestayAns+"\n" +"5. "+actualonlinetogetthisrateQus+"\n" +actualonlinetogetthisrateAns+"\n" +"6. "+actuallocationsafeQus+"\n" +actuallocationsafeAns+"\n" +"7. "+actualparkovernightQus+"\n" +actualparkovernightAns+"\n" +"8. "+actualgarageofferQus+"\n" +actualgarageofferAns);
		

	}

	public void validateParkingPass() throws Exception {

		Thread.sleep(3000);
		jsClick(ParkingPass);

		Thread.sleep(3000);
		jsClick(DoIneedtoprint);

		actualDoIneedtoprintQus = driver
				.findElement(By.xpath("(//div[text() = 'Do I need to print or display the parking pass?'])[2]"))
				.getText();
		String expectedMessage24 = "Do I need to print or display the parking pass?";
		assertEqual(actualDoIneedtoprintQus, expectedMessage24, "Do I need to print or display the parking pass?");

		actualDoIneedtoprintAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage25 = "Most of our locations do not require printed reservations, you can simply show the parking pass sent via email and phone number. For the few locations that do require a print-out, we make sure to list this in the spot’s instructions.";
		assertEqual(actualDoIneedtoprintAns, expectedMessage25,
				"Most of our locations do not require printed reservations,");

		Thread.sleep(3000);
		jsClick(DoIneedtoprint);

		Thread.sleep(3000);
		jsClick(CanItransfer);

		actualCanItransferQus = driver
				.findElement(By.xpath("(//div[text() = 'Can I transfer my parking pass to a different location?'])[2]"))
				.getText();
		String expectedMessage26 = "Can I transfer my parking pass to a different location?";
		assertEqual(actualCanItransferQus, expectedMessage26,
				"Can I transfer my parking pass to a different location?");

		actualCanItransferAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage27 = "Reservations cannot be transferred to different locations, as rates vary at different garages and parking lots, and different parking locations may be managed by different companies. That said, if your reservation hasn’t started yet, you can cancel it and book another spot at a different place!";
		assertEqual(actualCanItransferAns, expectedMessage27,
				"Reservations cannot be transferred to different locations,");

		Thread.sleep(3000);
		jsClick(CanItransfer);

		Thread.sleep(3000);
		jsClick(findmyparkingpass);

		actualfindmyparkingpassQus = driver.findElement(By.xpath(
				"/html/body/app-root/div/app-layout-web/div/app-how-works-page/div/section[2]/div/div/div[2]/div/accordion/accordion-group[3]/div/div[1]/div/div/button/div"))
				.getText();
		String expectedMessage28 = "I didn't receive / can't find my parking pass";
		assertEqual(actualfindmyparkingpassQus, expectedMessage28, "I didn't receive / can't find my parking pass");

		actualfindmyparkingpassAns = driver
				.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div")).getText();
		String expectedMessage29 = "You should receive a confirmation via email and phone number after booking a spot. Parking passes are sent to the email address and phone number that was used to book. If you have not received your parking pass, please reach out to us at support@parkroll.com";
		assertEqual(actualfindmyparkingpassAns, expectedMessage29,
				"You should receive a confirmation via email and phone number after booking a spot.");

		Thread.sleep(3000);
		jsClick(findmyparkingpass);

		Thread.sleep(3000);
		jsClick(cancelthereservation);

		actualcancelthereservationQus = driver
				.findElement(By.xpath("(//div[text() = 'How do I cancel the reservation?'])[2]")).getText();
		String expectedMessage30 = "How do I cancel the reservation?";
		assertEqual(actualcancelthereservationQus, expectedMessage30, "How do I cancel the reservation?");

		actualcancelthereservationAns = driver
				.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div")).getText();
		String expectedMessage31 = "Free cancelation up to the reservation start time. Once the reservation time has started it can’t be canceled or refunded. For cancellation, please contact our customer care at support@parkroll.com . We’re happy to help you! Note: This is our standard cancelation policy, but in some cases, exceptions may apply. We will communicate where a different policy applies.";
		assertEqual(actualcancelthereservationAns, expectedMessage31,
				"Free cancelation up to the reservation start time.");

		Thread.sleep(3000);
		jsClick(cancelthereservation);

		Thread.sleep(3000);
		jsClick(HowdoIadd);

		actualHowdoIaddQus = driver
				.findElement(By.xpath("(//div[text() = 'How do I add more time to my parking pass?'])[2]")).getText();
		String expectedMessage32 = "How do I add more time to my parking pass?";
		assertEqual(actualHowdoIaddQus, expectedMessage32, "How do I add more time to my parking pass?");

		actualHowdoIaddAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage33 = "You can extend the end time of your reservation by using the “Extend parking” option in parkroll.com";
		assertEqual(actualHowdoIaddAns, expectedMessage33, "You can extend the end time of your reservation");

		Thread.sleep(3000);
		jsClick(HowdoIadd);
		
		consoleExport("C:\\Users\\Apolis\\eclipse-workspace\\ParkRoll\\Frequently Asked Questions\\Parking Pass.txt", "1. "+actualDoIneedtoprintQus+"\n"+actualDoIneedtoprintAns+"\n"+"2. "+actualCanItransferQus+"\n"+actualCanItransferAns+"\n"+"3. "+actualfindmyparkingpassQus+"\n"+actualfindmyparkingpassAns+"\n"+"4. "+actualcancelthereservationQus+"\n"+actualcancelthereservationAns+"\n"+"5. "+actualHowdoIaddQus+"\n"+actualHowdoIaddAns);

	}

	public void validateAccountingBilling() throws Exception {

		Thread.sleep(3000);
		jsClick(Accounting);

		Thread.sleep(3000);
		jsClick(CanIdelete);

		actualCanIdeleteQus = driver
				.findElement(By.xpath("(//div[text() = 'Can I delete and unsubscribe from my account?'])[2]"))
				.getText();
		String expectedMessage10 = "Can I delete and unsubscribe from my account?";
		assertEqual(actualCanIdeleteQus, expectedMessage10, "Can I delete and unsubscribe from my account?");

		actualCanIdeleteAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage11 = "To deactivate your ParkRoll account, please reach out to us at support@parkroll.com";
		assertEqual(actualCanIdeleteAns, expectedMessage11, "To deactivate your ParkRoll account");

		Thread.sleep(3000);
		jsClick(CanIdelete);

		Thread.sleep(3000);
		jsClick(Isyoursite);

		actualIsyoursiteQus = driver.findElement(By.xpath("(//div[text() = 'Is your site secure?'])[2]")).getText();
		String expectedMessage12 = "Is your site secure?";
		assertEqual(actualIsyoursiteQus, expectedMessage12, "Is your site secure?");

		actualIsyoursiteAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage13 = "Yes! We have a secure checkout process. All our billing goes through Stripe and PayPal, a multi-million-dollar company that operates in 20 countries, and we don’t store full credit card information anywhere on our site. Feel free to visit https://stripe.com/and https://www.paypal.com/ for more information.";
		assertEqual(actualIsyoursiteAns, expectedMessage13, "Yes! We have a secure checkout process.");

		Thread.sleep(3000);
		jsClick(Isyoursite);

		Thread.sleep(3000);
		jsClick(whenwill);

		actualwhenwillQus = driver.findElement(By.xpath("(//div[text() = 'When will my card be charged?'])[2]"))
				.getText();
		String expectedMessage14 = "When will my card be charged?";
		assertEqual(actualwhenwillQus, expectedMessage14, "When will my card be charged?");

		actualwhenwillAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage15 = "Your card is charged when you press “pay now”, not when the reservation starts or ends.";
		assertEqual(actualwhenwillAns, expectedMessage15,
				"Your card is charged when you press “pay now”, not when the reservation starts or ends.");

		Thread.sleep(3000);
		jsClick(whenwill);

		Thread.sleep(3000);
		jsClick(Howlongdoes);

		actualHowlongdoesQus = driver.findElement(By.xpath("(//div[text() = 'How long does a refund take?'])[2]"))
				.getText();
		String expectedMessage16 = "How long does a refund take?";
		assertEqual(actualHowlongdoesQus, expectedMessage16, "How long does a refund take?");

		actualHowlongdoesAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage17 = "Depending on your bank or credit card company, a refund can take 5 to 7 business days to post on the account.";
		assertEqual(actualHowlongdoesAns, expectedMessage17, "Depending on your bank or credit card company,");

		Thread.sleep(3000);
		jsClick(Howlongdoes);

		Thread.sleep(3000);
		jsClick(HowdoIknow);

		actualHowdoIknowQus = driver
				.findElement(By.xpath("(//div[text() = 'How do I know if my payment went through?'])[2]")).getText();
		String expectedMessage18 = "How do I know if my payment went through?";
		assertEqual(actualHowdoIknowQus, expectedMessage18, "How do I know if my payment went through?");

		actualHowdoIknowAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage19 = "If your payment goes through, you’ll see a confirmation page with a Reservation ID number, your confirmation number for the reservation. You’ll also receive a confirmation via email and phone number containing your parking pass immediately. If you haven’t received a confirmation email and you don’t see any charges on your card, the payment has not gone through.";
		assertEqual(actualHowdoIknowAns, expectedMessage19,
				"If your payment goes through, you’ll see a confirmation page with a Reservation ID number");

		Thread.sleep(3000);
		jsClick(HowdoIknow);

		Thread.sleep(3000);
		jsClick(CanIuseApplePay);

		actualCanIuseApplePayQus = driver
				.findElement(By.xpath("(//div[text() = 'Can I use Apple Pay/Android Pay?'])[2]")).getText();
		String expectedMessage20 = "Can I use Apple Pay/Android Pay?";
		assertEqual(actualCanIuseApplePayQus, expectedMessage20, "Can I use Apple Pay/Android Pay?");

		actualCanIuseApplePayAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage21 = "Yes! As long as you have Apple Pay or Android Pay set up on your phone and turned on, those purchase options will automatically show up on the checkout page.";
		assertEqual(actualCanIuseApplePayAns, expectedMessage21,
				"Yes! As long as you have Apple Pay or Android Pay set up on your phone and turned on");

		Thread.sleep(3000);
		jsClick(CanIuseApplePay);

		Thread.sleep(3000);
		jsClick(myparkingpass);

		actualmyparkingpassQus = driver.findElement(By.xpath("(//div[text() = 'Can I sell my parking pass?'])[2]"))
				.getText();
		String expectedMessage22 = "Can I sell my parking pass?";
		assertEqual(actualmyparkingpassQus, expectedMessage22, "Can I sell my parking pass?");

		actualmyparkingpassAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage23 = "Unfortunately, selling our parking passes through a third-party site is a violation of our terms and conditions. When our parking passes are sold through a third-party site, we no longer have the driver’s contact information, which can cause a lot of issues. You can always cancel your reservation before it begins if your plans change!";
		assertEqual(actualmyparkingpassAns, expectedMessage23,
				"Unfortunately, selling our parking passes through a third-party site is a violation of our terms and conditions.");

		Thread.sleep(3000);
		jsClick(myparkingpass);

		consoleExport("C:\\Users\\Apolis\\eclipse-workspace\\ParkRoll\\Frequently Asked Questions\\AccountingORBilling.txt", "1. "+actualCanIdeleteQus+"\n"+actualCanIdeleteAns+"\n"+"2. "+actualIsyoursiteQus+"\n"+actualIsyoursiteAns+"\n"+"3. "+actualwhenwillQus+"\n"+actualwhenwillAns+"\n"+"4. "+actualHowlongdoesQus+"\n"+actualHowlongdoesAns+"\n"+"5. "+actualHowdoIknowQus+"\n"+actualHowdoIknowAns+"\n"+"6. "+actualCanIuseApplePayQus+"\n"+actualCanIuseApplePayAns+"\n"+"7. "+actualmyparkingpassQus+"\n"+actualmyparkingpassAns);
	}

	public void validateRentyourParkingSpace() throws Exception {

		Thread.sleep(3000);
		jsClick(RentyourParkingSpace);

		Thread.sleep(3000);
		jsClick(SpacewithParkRoll);

		actualSpacewithParkRollQus = driver
				.findElement(By.xpath("(//div[text()='How can I rent my Parking Space with ParkRoll?'])[2]")).getText();
		String expectedMessage6 = "How can I rent my Parking Space with ParkRoll?";
		assertEqual(actualSpacewithParkRollQus, expectedMessage6, "How can I rent my Parking Space with ParkRoll?");

		actualSpacewithParkRollAns = driver
				.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div")).getText();
		String expectedMessage7 = "We’re always happy to help you get your spot listed on ParkRoll. You can list your spot with us here (https://www.parkroll.com/parking-rentals). After submitting your information, our ParkRoll admin who oversees the location will reach out to you to finalize details. The space is still in your control. You get to set the prices and available spots, and you will have a dedicated ParkRoll admin to help you work out the details and be your point of contact with ParkRoll.";
		assertEqual(actualSpacewithParkRollAns, expectedMessage7, "No refund will be done for unused spots");

		Thread.sleep(3000);
		jsClick(SpacewithParkRoll);

		Thread.sleep(3000);
		jsClick(ParkingSpace);

		actualParkingSpaceQus = driver
				.findElement(
						By.xpath("(//div[text()='What is the process involved in renting the Parking Space?'])[2]"))
				.getText();
		String expectedMessage8 = "What is the process involved in renting the Parking Space?";
		assertEqual(actualParkingSpaceQus, expectedMessage8,
				"What is the process involved in renting the Parking Space?");

		actualParkingSpaceAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage9 = "List in a Click – Fill out the form available in https://www.parkroll.com/parking-rentals Start Renting - Set your own price & earn profits Get Paid on time - Track your income and earn more profits.";
		assertEqual(actualParkingSpaceAns, expectedMessage9,
				"List in a Click – Fill out the form available in https://www.parkroll.com");

		Thread.sleep(3000);
		jsClick(ParkingSpace);
		
		consoleExport("C:\\Users\\Apolis\\eclipse-workspace\\ParkRoll\\Frequently Asked Questions\\Rent your Parking Space.txt", "1. "+actualSpacewithParkRollQus+"\n"+actualSpacewithParkRollAns+"\n"+"2. "+actualParkingSpaceQus+"\n"+actualParkingSpaceAns);

	}

	public void validateGroupReservations() throws Exception {

		Thread.sleep(5000);
		jsClick(GroupReservation);

		Thread.sleep(3000);
		jsClick(bulkreservations);

		actualbulkreservationsQus = driver
				.findElement(By.xpath("(//div[text()='Can I make group/bulk reservations?'])[2]")).getText();
		String expectedMessage2 = "Can I make group/bulk reservations?";
		assertEqual(actualbulkreservationsQus, expectedMessage2, "Can I make group/bulk reservations?");

		actualbulkreservationsAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage3 = "Yes! We have an option for Group reservation where you can make group/bulk reservations. After purchasing the reservation, you can simply forward the parking pass to whom you want to share with, to provide the further details with ParkRoll and receive the confirmation via email and phone number.";
		assertEqual(actualbulkreservationsAns, expectedMessage3, "Yes! We have an option for Gr");

		Thread.sleep(3000);
		jsClick(bulkreservations);

		Thread.sleep(5000);
		jsClick(GroupReservation);

		Thread.sleep(3000);
		jsClick(Willrefundbedone);

		actualWillrefundbedoneQus = driver
				.findElement(
						By.xpath("(//div[text()='Will refund be done for unused spots in Group reservation?'])[2]"))
				.getText();
		String expectedMessage4 = "Will refund be done for unused spots in Group reservation?";
		assertEqual(actualWillrefundbedoneQus, expectedMessage4,
				"Will refund be done for unused spots in Group reservation?");

		actualWillrefundbedoneAns = driver.findElement(By.xpath("//div[@class='panel-collapse collapse in show']//div"))
				.getText();
		String expectedMessage5 = "No refund will be done for unused spots. For further assistance, please reach out to us at support@parkroll.com";
		assertEqual(actualWillrefundbedoneAns, expectedMessage5, "No refund will be done for unused spots");

		Thread.sleep(3000);
		jsClick(Willrefundbedone);

		consoleExport("C:\\Users\\Apolis\\eclipse-workspace\\ParkRoll\\Frequently Asked Questions\\Group Reservations.txt", "1. "+actualbulkreservationsQus+"\n"+actualbulkreservationsAns+"\n"+"2. "+actualWillrefundbedoneQus+"\n"+actualWillrefundbedoneAns);
	}

}
