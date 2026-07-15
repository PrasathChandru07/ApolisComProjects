package org.pom;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Spa extends FunctionalLibrary {

//	SPA module automation test script 
	
	public WebDriver driver;

	public Spa(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "(//a[text()='Our Services'])[1]")
	public WebElement ourServiceMO;

	@FindBy(xpath = "(//a[text()='SPA'])[1]")
	public WebElement spaBtn;

	@FindBy(xpath = "(//div[@class='col-12'])[1]")
	public WebElement spaPara;

	@FindBy(xpath = "(//div[@class='col-12'])[1]")
	public WebElement acnePara;

	@FindBy(xpath = "(//div[@class='spa-grid-item'])")
	public WebElement rejuvenatingAntiAgingPara;

	@FindBy(xpath = "(//div[@class='col-12'])[1]")
	public WebElement rosaceaPara;

	@FindBy(xpath = "(//div[@class='spa-grid-item'])")
	public WebElement ClassicSkincarePara;

	public void SpaButton() throws Exception {

		moveToElement(ourServiceMO);
		actionClickElement(spaBtn);

	}

	public void SpaContent() throws Exception {

		Thread.sleep(3000);
		String spaParagraph = getElementText(spaPara);
		System.out.println(spaParagraph);

	}

	public void acneSpaButton() throws Exception {

		jsElementClick("(//a[text()='Acne'])");

	}

	public void acneContent() throws Exception {
		Thread.sleep(3000);
		String acneParagraph = getElementText(acnePara);
		System.out.println(acneParagraph);

		navigateBack();

	}

	public void rejuvenatingAntiAgingButton() throws Exception {

		jsElementClick("(//a[text()='Rejuvenating / Anti-Aging'])");

	}

	public void rejuvenatingAntiAgingContent() throws Exception {
		Thread.sleep(3000);
		String rejuvenatingAntiAgingParagraph = getElementText(rejuvenatingAntiAgingPara);
		System.out.println(rejuvenatingAntiAgingParagraph);

		navigateBack();

	}

	public void rosaceaSpaButton() throws Exception {
		jsElementClick("(//a[text()='Rosacea'])");

	}

	public void rosaceaContent() throws Exception {
		Thread.sleep(3000);
		String rosaceaParaParagraph = getElementText(rosaceaPara);
		System.out.println(rosaceaParaParagraph);

		navigateBack();

	}

	public void classicSkincareSpaButton() throws Exception {
		jsElementClick("(//a[text()='Classic Skincare'])");

	}

	public void ClassicSkincareContent() throws Exception {
		Thread.sleep(3000);
		String ClassicSkincareParagraph = getElementText(ClassicSkincarePara);
		System.out.println(ClassicSkincareParagraph);

	}

}
