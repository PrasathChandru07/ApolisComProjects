package org.pom;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MedicalPage extends FunctionalLibrary {

//	Automation script for Medical Module Ocean skin and vein
	
	public WebDriver driver;

	public MedicalPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "(//a[text()='Our Services'])[1]")
	public WebElement ourServiceMO;

	@FindBy(xpath = "(//a[text()='Medical'])[1]")
	public WebElement medical;

	@FindBy(xpath = "(//div[@class='row'])[1]")
	public WebElement medicalParagraph;

	@FindBy(xpath = "(//div[@class='col-12'])")
	public WebElement acnePara;

	@FindBy(xpath = "//div[@class='col-12']")
	public WebElement allergies;

	@FindBy(xpath = "/html/body/section[3]/div/div/div[2]")
	public WebElement eczema;

	public void medical() throws Exception {

		moveToElement(ourServiceMO);
		actionClickElement(medical);

	}

	public void medicalParagraph() throws Exception {
		String medicalPara = getElementText(medicalParagraph);
		System.out.println(medicalPara);
	}

//	Acne button
	public void acneButton() throws Exception {

		jsElementClick("/html/body/section[3]/div/div/ul/li[1]/div/div/a");

	}

	public void acneParagraph() throws Exception {
		Thread.sleep(10000);
		String acneparagraph = getElementText(acnePara);
		System.out.println(acneparagraph);

	}

	public void medicalPage() throws Exception {
		navigateBack();
	}

//	Allergies
	public void allergiesButton() throws Exception {

		jsElementClick("/html/body/section[3]/div/div/ul/li[2]/div/div/a");
	}

	public void allergiesParagraph() throws Exception {
		Thread.sleep(10000);
		String allergiesPara = getElementText(allergies);
		System.out.println(allergiesPara);
	}

	public void medicalPage1() throws Exception {
		navigateBack();
	}

//	Eczema 
	public void eczemaButton() throws Exception {

		jsElementClick("/html/body/section[3]/div/div/ul/li[3]/div/div/a");
	}

	public void eczemaParagraph() throws Exception {
		Thread.sleep(10000);
		String eczemaPara = getElementText(eczema);
		System.out.println(eczemaPara);
	}

	public void medicalPage2() throws Exception {
		navigateBack();
	}

//	Melasma
	public void melasmaButton() throws Exception {

		jsElementClick("/html/body/section[3]/div/div/ul/li[4]/div/div/a");
	}

	public void melasmaParagraph() throws Exception {
		Thread.sleep(15000);

		String melasmaPara = findbyXpath("(//div[@class='col-6'])[2]").getText();
		System.out.println(melasmaPara);
	}

	public void medicalPage3() throws Exception {
		navigateBack();
	}

//	Rashes 
	public void rashesButton() throws Exception {

		jsElementClick("/html/body/section[3]/div/div/ul/li[5]/div/div/a");
	}

	public void rashesParagraph() throws Exception {

		Thread.sleep(10000);
		String rashesPara = findbyXpath("(//div[@class='col-6'])[2]").getText();

		System.out.println(rashesPara);
	}

	public void medicalPage4() throws Exception {
		navigateBack();

	}

//	Rhinophya
	public void rhinophymaButton() throws Exception {

		jsElementClick("/html/body/section[3]/div/div/ul/li[6]/div/div/a");
	}

	public void rhinophymaParagraph() throws Exception {
		Thread.sleep(10000);
		String rhinopymaPara = findbyXpath("(//div[@class='common-content'])[1]").getText();
		System.out.println(rhinopymaPara);
	}

	public void medicalPage5() throws Exception {
		navigateBack();
	}

//	Rosacea 
	public void rosaceaButton() throws Exception {

		jsElementClick("/html/body/section[3]/div/div/ul/li[7]/div/div/a");

	}

	public void rosacea_Paragraph() throws Exception {
		Thread.sleep(10000);
		String rosaceaParagraph = findbyXpath("/html/body/section[3]/div/div/div[2]").getText();
		System.out.println(rosaceaParagraph);
	}

	public void medicalPage6() throws Exception {
		navigateBack();
	}

//	Skin cancer
	public void skinCancerButton() throws Exception {

		jsElementClick("(//a[text()='SKIN CANCER'])");
	}

	public void skinCancerParagraph() throws Exception {
		Thread.sleep(10000);
		String skincancerPara = findbyXpath("(//div[@class='common-content'])").getText();
		System.out.println(skincancerPara);
	}

	public void backMedicalPage7() throws Exception {
		navigateBack();
	}

//	Skin growth
	public void skinGrowthButton() throws Exception {

		jsElementClick("//a[text()='SKIN GROWTHS']");
	}

	public void skinGrowthParagraph() throws Exception {
		Thread.sleep(10000);
		String skinGrowthPara = findbyXpath("(//div[@class='col-6'])[2]").getText();
		System.out.println(skinGrowthPara);
	}

	public void skinTagsButton() throws Exception {

		jsElementClick("(//span[text()='Skin Tags'])");
	}

//	Skin tags
	public void skinTagsParagraph() throws Exception {
		Thread.sleep(10000);
		String skinTagsPara = findbyXpath("(//div[@class='col-6'])[1]").getText();
		System.out.println(skinTagsPara);
	}

	public void skinGrowthPage() throws Exception {
		navigateBack();
	}

//	Angiomas
	public void angiomasButton() throws Exception {

		jsElementClick("(//span[text()='Angiomas'])");

	}

	public void angiomasParagraph() throws Exception {
		Thread.sleep(10000);
		String angiomasPara = findbyXpath("(//div[@class='col-6'])[1]").getText();
		System.out.println(angiomasPara);
		navigateBack();

	}

//	Cysts 
	public void CystsButton() throws Exception {

		jsElementClick("(//span[text()='Cysts'])");

	}

	public void CystsParagraph() throws Exception {
		Thread.sleep(10000);
		String cystsPara = findbyXpath("(//div[@class='col-6'])[1]").getText();
		System.out.println(cystsPara);
		navigateBack();

	}

//	Fatty Tumors Lipomas
	public void fattyTumorsLipomasButton() throws Exception {

		jsElementClick("/html/body/div[3]/div[1]/div/div/div/button[2]");

		jsElementClick("(//span[text()='Fatty / Tumors / Lipomas'])");

	}

	public void fattyTumorsLipomasParagraph() throws Exception {

		Thread.sleep(10000);
		String fattyTumorsPara = findbyXpath("(//div[@class='col-6'])[1]").getText();
		System.out.println(fattyTumorsPara);
		navigateBack();
	}

//	Moles
	public void molesButton() throws Exception {

		jsElementClick("/html/body/div[3]/div[1]/div/div/div/button[2]");

		jsElementClick("/html/body/div[3]/div[1]/div/div/div/div/div/div[8]/div/a/span");
	}

	public void molesParagraph() throws Exception {
		Thread.sleep(10000);
		String molesPara = findbyXpath("(//div[@class='col-6'])[1]").getText();
		System.out.println(molesPara);
		navigateBack();

	}

//	Keloids 
	public void keloidsButton() throws Exception {

		jsElementClick("/html/body/div[3]/div[1]/div/div/div/button[2]");

		jsElementClick("/html/body/div[3]/div[1]/div/div/div/div/div/div[9]/div/a/span");
	}

	public void keloidsParagraph() throws Exception {
		Thread.sleep(10000);
		String keloidsPara = findbyXpath("(//div[@class='col-6'])[1]").getText();
		System.out.println(keloidsPara);
		navigateBack();
	}

	public void seborrheicKeratosisButton() throws Exception {

		jsElementClick("/html/body/div[3]/div[1]/div/div/div/button[2]");

		jsElementClick("/html/body/div[3]/div[1]/div/div/div/div/div/div[10]/div/a/span");
	}

//	Seborrheic Keratosis
	public void seborrheicKeratosisParagraph() throws Exception {
		Thread.sleep(10000);
		String seborrheicPara = findbyXpath("(//div[@class='col-6'])[1]").getText();
		System.out.println(seborrheicPara);
		navigateBack();

	}

//	Skin Infections
	public void skinInfectionsButton() throws Exception {

		jsElementClick("/html/body/section[3]/div/div/ul/li[10]/div/div/a");

	}

	public void skinInfectionsParagraph() throws Exception {
		Thread.sleep(3000);
		String skinInfectionsPara = findbyXpath("(//div[@class='col-6'])[2]").getText();
		System.out.println(skinInfectionsPara);
		Thread.sleep(3000);
		String skinInfectionsPara1 = findbyXpath("(//div[@class='col-12'])[1]").getText();
		System.out.println(skinInfectionsPara1);
		Thread.sleep(3000);
		String skinInfectionsPara2 = findbyXpath("(//div[@class='col-12'])[2]").getText();
		System.out.println(skinInfectionsPara2);
		Thread.sleep(3000);
		String skinInfectionsPara3 = findbyXpath("(//div[@class='col-12'])[3]").getText();
		System.out.println(skinInfectionsPara3);
		Thread.sleep(3000);
		String skinInfectionsPara4 = findbyXpath("(//div[@class='col-12'])[4]").getText();
		System.out.println(skinInfectionsPara4);
		navigateBack();
	}

//	Psoriasis
	public void psoriasisButton() throws Exception {

		jsElementClick("/html/body/section[3]/div/div/ul/li[11]/div/div/a");

	}

	public void psoriasisParagraph() throws Exception {
		String psoriasisParagraph = findbyXpath("(//div[@class='col-6'])[2]").getText();
		System.out.println(psoriasisParagraph);
		navigateBack();

	}

//	Pediatric Dermatology
	public void pediatricDermatologyButton() throws Exception {

		jsElementClick("/html/body/section[3]/div/div/ul/li[12]/div/div/a");

	}

	public void pediatricDermatologyParagraph() throws Exception {
		String pediatricDermatologyParagraph = findbyXpath("(//div[@class='col-12'])[2]").getText();
		System.out.println(pediatricDermatologyParagraph);
		navigateBack();

	}

}
