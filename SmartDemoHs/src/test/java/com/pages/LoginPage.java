package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;

    public LoginPage(WebDriver driver) {
    	
        this.driver=driver;
    }

    By username=By.xpath("//input[@id='ul-username']");

    By password=By.xpath("//input[@id='ul-password']");

    By loginBtn=By.xpath("//button[@type='submit']");

    public void openWebsite() {

        driver.get("https://demo.smart-hospital.in/site/userlogin");
    }

    public void enterUsername(String uname) {

        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(uname);
    }

    public void enterPassword(String pwd) {

        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pwd);
    }

    public void clickLogin() {

        driver.findElement(loginBtn).click();
    }

}
