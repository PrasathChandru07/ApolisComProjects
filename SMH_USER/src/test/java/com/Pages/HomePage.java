package com.Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	WebDriver driver;
	WebDriverWait wait;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// Hospital Logo
	By hospitalLogo = By.xpath("//img[contains(@class,'brand-logo-md')]");

	// Navigation Menu
	By navigationMenu = By.xpath("//nav[@aria-label='Primary']");

	// Banner
	By banner = By.xpath("//section[contains(@class,'hero')]");

	// Our Location
	By ourLocation = By.xpath("//*[contains(text(),'Our Location')]");

	// Footer
	By footer = By.tagName("footer");

	public boolean isLogoDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(hospitalLogo)).isDisplayed();
	}

	public boolean isNavigationMenuDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(navigationMenu)).isDisplayed();
	}

	public boolean isBannerDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(banner)).isDisplayed();
	}

	public boolean isOurLocationDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(ourLocation)).isDisplayed();
	}

	public boolean isFooterDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(footer)).isDisplayed();
	}

}