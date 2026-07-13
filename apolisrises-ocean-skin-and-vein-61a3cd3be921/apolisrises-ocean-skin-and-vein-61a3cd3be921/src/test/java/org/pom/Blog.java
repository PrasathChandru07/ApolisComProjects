package org.pom;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Blog extends FunctionalLibrary {

//	Automation testing script for blog page module 
	
	public WebDriver driver;

	public Blog(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(id = "author")
	public WebElement name;

	@FindBy(id = "email")
	public WebElement email;

	@FindBy(id = "comment")
	public WebElement comment;

	@FindBy(xpath = "(//div[@class='blog-container'])[2]")
	public WebElement successfulMessage;


	public void enterBlogPage() throws Exception {

		jsElementClick("(//a[text()='Blog'])[1]");

	}

	public void exploreNonSurgicalOptionPost() throws Exception {

		jsElementClick("//h1[text()='Explore a Non-Surgical Option']");

	}

	public void likeExploreNonSurgicalOptionPost() throws Exception {

		jsElementClick("(//a[@class='pld-like-trigger pld-like-dislike-trigger '])[1]");

	}

	public void userEnterName() throws Exception {

		String fullName = getData("Blog Details", 1, 0);
		elementSendKeys(name, fullName);

	}

	public void userEnterEmail() throws Exception {

		String emailId = getData("Blog Details", 1, 1);
		elementSendKeys(email, emailId);

	}

	public void userEnterComment() throws Exception {

		String comments = getData("Blog Details", 1, 2);
		elementSendKeys(comment, comments);

	}

	public void postCommentNonSurgicalOption() throws Exception {

		jsElementClick("//input[@id='submit']");

	}

	public void getSuccessMessage() throws Exception {

		elementscreenShot("(//div[@class='blog-container'])[2]");
		
		
		quitBrowser();

	}

}
