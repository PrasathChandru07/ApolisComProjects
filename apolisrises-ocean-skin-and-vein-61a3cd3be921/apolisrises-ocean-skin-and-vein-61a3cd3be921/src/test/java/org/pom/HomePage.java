package org.pom;


import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends FunctionalLibrary  {
	
//	Automation script for home page Ocean skin and vein

	public WebDriver driver;

	public HomePage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "(//a[text()='Meet Our Team'])[1]")
	public WebElement meetOurTeam;

//	meet our team page 
	public void meetOurTeam() throws Exception {
		elementClick(meetOurTeam);
	}

	public void readMeetOurTeamPara() throws Exception {

		String teamBanner = findbyXpath("//div[@class='team-banner']").getText();
		System.out.println(teamBanner);
	
	}

//	Divya Shokeen button
	public void divyaShokeenReadMoreButton() throws Exception {
		jsElementClick("(//a[text()='Read More'])[1]");

	}

	public void divyaShokeenParagraph() throws Exception {
		Thread.sleep(10000);
		String divyaShokeenPara = findbyXpath("//div[@class='medical-content']").getText();
		System.out.println(divyaShokeenPara);

	}

	public void backAgainMeetOurTeam1() throws Exception {
		navigateBack();
	}

//	Raj Khalsa button
	public void rajKhalsaReadMoreButton() throws Exception {
		jsElementClick("(//a[text()='Read More'])[2]");
	}

	public void rajKhalsaParagraph() throws Exception {
		Thread.sleep(10000);
		String rajPara = findbyXpath("//div[@class='medical-content']").getText();
		System.out.println(rajPara);
	}

	public void backAgainMeetOurTeam2() throws Exception {
		navigateBack();
	}

//	Nikki Tang Md
	public void nikkiTangMdReadMoreButton() throws Exception {
		jsElementClick("(//a[text()='Read More'])[3]");
	}

	public void nikkiTangMdParagraph() throws Exception {
		Thread.sleep(10000);
		String nikkiPara = findbyXpath("//div[@class='medical-content']").getText();
		System.out.println(nikkiPara);
	}

	public void backAgainMeetOurTeam3() throws Exception {
		navigateBack();
	}

//	Anh Dao Le button
	public void anhDaoLeReadMoreButton() throws Exception {
		jsElementClick("(//a[text()='Read More'])[4]");
	}

	public void anhDaoLeParagraph() throws Exception {
		Thread.sleep(10000);
		String anhPara = findbyXpath("//div[@class='medical-content']").getText();
		System.out.println(anhPara);
	}

	public void backAgainMeetOurTeam4() throws Exception {
		navigateBack();
	}

//	Rita Balayan button
	public void ritaBalyanReadMoreButton() throws Exception {
		jsElementClick("(//a[text()='Read More'])[5]");
	}

	public void ritaBalyanParagraph() throws Exception {
		System.out.println("Rita Balayan paragraph is missing");
	}

	public void backAgainMeetOurTeam5() throws Exception {
		navigateBack();
	}

//	Melissa Maurer button
	public void melissaMaurerReadMoreButton() throws Exception {
		jsElementClick("(//a[text()='Read More'])[6]");
	}

	public void melissaMaurerParagraph() throws Exception {
		Thread.sleep(10000);
		String melissaMaurerPara = findbyXpath("//div[@class='medical-content']").getText();
		System.out.println(melissaMaurerPara);
	}

	public void backAgainMeetOurTeam6() throws Exception {
		navigateBack();
	}

//	Isabel Nguyen button
	public void isabelNguyenReadMoreButton() throws Exception {
		jsElementClick("(//a[text()='Read More'])[7]");
	}

	public void isabelNguyenParagraph() throws Exception {
		Thread.sleep(10000);
		String isabelPara = findbyXpath("//div[@class='medical-content']").getText();
		System.out.println(isabelPara);
	}

	public void backAgainMeetOurTeam7() throws Exception {
		navigateBack();
	}

//	Stefani Cortright
	public void stefaniCortrightReadMoreButton() throws Exception {
		jsElementClick("(//a[text()='Read More'])[8]");
	}

	public void stefaniCortrightParagraph() throws Exception {
		Thread.sleep(10000);
		String stefaniPara = findbyXpath("//div[@class='medical-content']").getText();
		System.out.println(stefaniPara);
	}

	public void backAgainMeetOurTeam8() throws Exception {
		navigateBack();
	}

	public void medParagraph() throws Exception {

		String medPara = findbyXpath("(//div[@class='row'])[1]").getText();
		System.out.println(medPara);

	}

}
