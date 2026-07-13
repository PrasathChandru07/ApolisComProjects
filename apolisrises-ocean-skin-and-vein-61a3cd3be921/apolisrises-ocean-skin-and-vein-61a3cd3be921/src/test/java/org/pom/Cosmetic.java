package org.pom;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cosmetic extends FunctionalLibrary {

//	Ocean skin and vein Cosmetic module automation script
	public WebDriver driver;

	public Cosmetic(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "(//a[text()='Our Services'])[1]")
	public WebElement ourServiceMO;

	@FindBy(xpath = "(//a[text()='Cosmetic'])[1]")
	public WebElement Cosmetic;

	@FindBy(xpath = "(//div[@class='col-6'])[2]")
	public WebElement acneScars;

	@FindBy(xpath = "(//div[@class='col-6'])[2]")
	public WebElement acneScarsPara;

	@FindBy(xpath = "(//div[@class='col-6'])[2]")
	public WebElement agingHandsPara;

	@FindBy(xpath = "(//div[@class='col-6'])[2]")
	public WebElement cellulitePara;

	@FindBy(xpath = "(//div[@class='col-6'])[2]")
	public WebElement darkCirclesPara;

	@FindBy(xpath = "(//div[@class='col-6'])[2]")
	public WebElement hairLossPara;

	@FindBy(xpath = "(//div[@class='col-6'])[2]")
	public WebElement lipsPara;

	@FindBy(xpath = "(//div[@class='col-6'])[2]")
	public WebElement neckSculptPara;

	@FindBy(xpath = "(//div[@class='col-6'])[2]")
	public WebElement poreSizePara;

	@FindBy(xpath = "(//div[@class='col-6'])[2]")
	public WebElement skinTagsPara;

	@FindBy(xpath = "(//div[@class='col-6'])[2]")
	public WebElement unevenTonePara;

	@FindBy(xpath = "(//div[@class='col-6'])[2]")
	public WebElement volumeLossPara;

	@FindBy(xpath = "(//div[@class='col-6'])[2]")
	public WebElement wrinklesPara;

	@FindBy(xpath = "(//div[@class='cosmetic-cont'])")
	public WebElement cosmeticsOurServicesPara;

//	Cosmetic module button

	public void cosmeticButton() throws Exception {

		moveToElement(ourServiceMO);
		actionClickElement(Cosmetic);

	}

//	ACNE cosmetic module button
	
	public void acneCosmeticButton() throws Exception {

		jsElementClick("(//a[text()='ACNE'])");
	}

	public void acneParagraph() throws Exception {
		String acnePara = getElementText(acneScars);
		System.out.println(acnePara);

		navigateBack();

	}

//	ACNE scars button
	
	public void acneScarsButton() throws Exception {

		jsElementClick("/html/body/section[3]/div/div/div[3]/div/div/a");

	}
	
	public void acneScarsParagraph() throws Exception {

		String acnescarsPara = getElementText(acneScarsPara);
		System.out.println(acnescarsPara);

		navigateBack();
	}

//	Aging hands button
	
	public void agingHandsButton() throws Exception {

		jsElementClick("/html/body/section[3]/div/div/div[4]/div/div/a");

	}

	public void agingHandsParagraph() throws Exception {

		String agingHandPara = getElementText(agingHandsPara);
		System.out.println(agingHandPara);

		navigateBack();

	}

//	Cellulite button
	
	public void celluliteButton() throws Exception {

		jsElementClick("(//a[text()='CELLULITE'])");
	}

	public void celluliteParagraph() throws Exception {

		String celluliteParagraph = getElementText(cellulitePara);
		System.out.println(celluliteParagraph);

		navigateBack();
	}

//	Dark circles button
	
	public void darkCirclesButton() throws Exception {
		jsElementClick("(//a[text()='DARK CIRCLES'])");

	}

	public void darkCirclesParagraph() throws Exception {

		String darkCirclesParagraph = getElementText(darkCirclesPara);
		System.out.println(darkCirclesParagraph);

		navigateBack();
	}
	
//	Hair loss button

	public void hairLossButton() throws Exception {
		jsElementClick("(//a[text()='HAIR LOSS'])");

	}

	public void hairLossParagraph() throws Exception {

		String hairLossParagraph = getElementText(hairLossPara);
		System.out.println(hairLossParagraph);

		navigateBack();
	}

//	Lips button
	
	public void lipsButton() throws Exception {

		jsElementClick("(//a[text()='LIPS'])");
	}

	public void lipsParagraph() throws Exception {

		String lipsParagraph = getElementText(lipsPara);
		System.out.println(lipsParagraph);

		navigateBack();

	}

//	Neck sculpt button
	
	public void neckSculptButton() throws Exception {

		jsElementClick("(//a[text()='NECK SCULPT'])");
	}

	public void neckSculptParagraph() throws Exception {
		String neckSculptParagraph = getElementText(neckSculptPara);
		System.out.println(neckSculptParagraph);

		navigateBack();

	}

//	Pore size button
	
	public void poreSizeButton() throws Exception {

		jsElementClick("(//a[text()='PORE SIZE'])");
	}

	public void poreSizeParagraph() throws Exception {

		String poreSizeParagraph = getElementText(poreSizePara);
		System.out.println(poreSizeParagraph);

		navigateBack();

	}

//	Skin tags button
	
	public void skinTagsinCosmeticButton() throws Exception {
		jsElementClick("(//a[text()='SKIN TAGS'])");

	}

	public void skinTagsParagraph() throws Exception {

		String skinTagsParagraph = getElementText(skinTagsPara);
		System.out.println(skinTagsParagraph);

		navigateBack();

	}

//	Uneven tone button
	
	public void unevenToneButton() throws Exception {
		jsElementClick("(//a[text()='UNEVEN TONE'])");

	}

	public void unevenToneParagraph() throws Exception {

		String unevenToneParagraph = getElementText(unevenTonePara);
		System.out.println(unevenToneParagraph);

		navigateBack();

	}

//	Volume loss button
	
	public void volumeLossButton() throws Exception {
		jsElementClick("(//a[text()='VOLUME LOSS'])");

	}

	public void volumeLossParagraph() throws Exception {

		String volumeLossParagraph = getElementText(volumeLossPara);
		System.out.println(volumeLossParagraph);

		navigateBack();

	}

//	Wrinkles button
	
	public void wrinklesButton() throws Exception {
		jsElementClick("(//a[text()='WRINKLES'])");

	}

	public void wrinklesParagraph() throws Exception {

		String wrinklesParagraph = getElementText(wrinklesPara);
		System.out.println(wrinklesParagraph);

		navigateBack();

	}

	public void cosmeticsOurServicesParagraph() throws Exception {

		String cosmeticsOurServicesParagraph = getElementText(cosmeticsOurServicesPara);
		System.out.println(cosmeticsOurServicesParagraph);

	}

}
