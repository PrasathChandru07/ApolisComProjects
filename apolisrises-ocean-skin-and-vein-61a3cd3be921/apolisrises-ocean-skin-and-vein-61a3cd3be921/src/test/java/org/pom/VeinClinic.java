package org.pom;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VeinClinic extends FunctionalLibrary {
	
//	Vein clinic module automation testing
	
	public WebDriver driver;

	public VeinClinic(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	@FindBy(xpath = "(//a[text()='Our Services'])[1]")
	public WebElement ourServiceMO;

	@FindBy(xpath = "(//a[text()='Vein Clinic'])[1]")
	public WebElement veinClinic;
	

	public void veinClinicPage() throws Exception {

		moveToElement(ourServiceMO);
		actionClickElement(veinClinic);
	}

	public void veinClinicParagraph() throws Exception {

		Thread.sleep(3000);
		String veinlinicPara = findbyXpath("(//div[@class='col-12'])[1]").getText();
		System.out.println(veinlinicPara);

		Thread.sleep(3000);
		String spiderVeinsPara = findbyXpath("(//div[@class='col-6'])[1]").getText();
		System.out.println(spiderVeinsPara);

		Thread.sleep(3000);
		String varicoseVeinsPara = findbyXpath("(//div[@class='col-6'])[2]").getText();
		System.out.println(varicoseVeinsPara);

		Thread.sleep(3000);
		String sclerotherapyPara = findbyXpath("(//div[@class='col-4'])[1]").getText();
		System.out.println(sclerotherapyPara);

		Thread.sleep(3000);
		String endovenousAblationPara = findbyXpath("(//div[@class='col-4'])[2]").getText();
		System.out.println(endovenousAblationPara);

		Thread.sleep(3000);
		String venaSealPara = findbyXpath("(//div[@class='col-4'])[3]").getText();
		System.out.println(venaSealPara);

	}

}
