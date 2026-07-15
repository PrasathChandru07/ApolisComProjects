package org.pom;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Surgical extends FunctionalLibrary {

//	Surgical page module automation testing
	
	public WebDriver driver;

	public Surgical(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "(//a[text()='Our Services'])[1]")
	public WebElement ourServiceMO;
	
	@FindBy(xpath = "(//a[text()='Surgical'])[1]")
	public WebElement surgical;

	public void surgicalPage() throws Exception {

		moveToElement(ourServiceMO);
		actionClickElement(surgical);
		
	}

	public void surgicalParagraph() throws Exception {
		Thread.sleep(3000);
		String surgicalPara = findbyXpath("(//div[@class='text-center custom-width'])[1]").getText();
		System.out.println(surgicalPara);

	}

//	Type of skin cancer button
	
	public void typesOfSkinCancerButton() throws Exception {

		jsElementClick("html/body/section[4]/div/div/div[1]/div/div/a");

	}

	public void skinCancerParagraph() throws Exception {
		Thread.sleep(3000);
		String skinCancerPara = findbyXpath("(//div[@class='col-12'])[1]").getText();
		System.out.println(skinCancerPara);
		
		
		Thread.sleep(3000);
		String bccPara = findbyXpath("(//div[@class='col-12'])[2]").getText();
		System.out.println(bccPara);

		
		Thread.sleep(3000);
		String sccPara = findbyXpath("(//div[@class='col-12'])[3]").getText();
		System.out.println(sccPara);
		
		Thread.sleep(3000);
		String malignantPara = findbyXpath("(//div[@class='col-12'])[4]").getText();
		System.out.println(malignantPara);

		
		Thread.sleep(3000);
		String actinicPara = findbyXpath("(//div[@class='col-12'])[5]").getText();
		System.out.println(actinicPara);

		navigateBack();

	}

	public void excisionsButton() throws Exception {
		jsElementClick("/html/body/section[4]/div/div/div[2]/div/div/a");
	}

	public void excisionsParagraph() throws Exception {
		
		Thread.sleep(3000);
		String excisionsPara = findbyXpath("(//div[@class='col-12'])[1]").getText();
		System.out.println(excisionsPara);
		
		Thread.sleep(3000);
		String excisionsPara1 = findbyXpath("(//div[@class='col-12'])[2]").getText();
		System.out.println(excisionsPara1);
		
		navigateBack();
	}

	public void mohsSurgeryButton() throws Exception {
		
		jsElementClick("/html/body/section[4]/div/div/div[3]/div/div/a");

	}

	public void mohsSurgeryParagraph() throws Exception {
		
		Thread.sleep(3000);
		String mohsSurgeryPara = findbyXpath("(//div[@class='col-12'])[1]").getText();
		System.out.println(mohsSurgeryPara);
		
		Thread.sleep(3000);
		String mohsSurgeryPara1 = findbyXpath("(//div[@class='col-12'])[2]").getText();
		System.out.println(mohsSurgeryPara1);
		
		navigateBack();

	}

	public void superficialRadiationSurgeryButton() throws Exception {
		
		jsElementClick("//a[text()='Superficial Radiation Surgery']");

	}

	public void superficialRadiationSurgeryParagraph() throws Exception {
		
		Thread.sleep(3000);
		String superficialPara = findbyXpath("(//div[@class='col-12'])[1]").getText();
		System.out.println(superficialPara);
		
		Thread.sleep(3000);
		String superficialPara1 = findbyXpath("(//div[@class='col-12'])[2]").getText();
		System.out.println(superficialPara1);

	}

}
