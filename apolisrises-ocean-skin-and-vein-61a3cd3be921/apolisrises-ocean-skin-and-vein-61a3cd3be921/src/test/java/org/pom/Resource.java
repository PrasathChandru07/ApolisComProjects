package org.pom;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Resource extends FunctionalLibrary {

//	Automation script for resource module 
	
	public WebDriver driver;

	public Resource(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "(//a[text()='Resource'])[1]")
	public WebElement resourceBtn;

	@FindBy(xpath = "(//div[@class='col-12'])[1]")
	public WebElement resourcePara;

	@FindBy(xpath = "(//div[@class='col-12'])[2]")
	public WebElement resourceInstruction;

	@FindBy(xpath = "/html/body/section[3]/div/div/div/div/div/a")
	public WebElement preandPostProcedureCareInformationBtn;

	public void resourceButton() throws Exception {

		elementClick(resourceBtn);

	}

	public void resourcePageContent() throws Exception {
		String resourceParagraph = getElementText(resourcePara);
		System.out.println(resourceParagraph);

		String resourceInstructionPara = getElementText(resourceInstruction);
		System.out.println(resourceInstructionPara);

	}
	public void preandPostProcedureCareInformationButton() throws Exception {
		jsElementClick("/html/body/section[3]/div/div/div/div/div/a");

		navigateBack();
		navigateBack();

	}
}
