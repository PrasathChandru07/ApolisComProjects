package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;

    public LoginPage(WebDriver driver) {

        this.driver = driver;
    }

    By username = By.id("username");
    By password = By.id("password");
    By signIn = By.xpath("//button[@type='submit']");

    public void enterUsername(String uname) {

        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(uname);
    }

    public void enterPassword(String pwd) {

        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pwd);
    }

    public void clickLogin() {

        driver.findElement(signIn).click();
    }

}


