package com.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage {

    WebDriver driver;
    WebDriverWait wait;

    public DashboardPage(WebDriver driver) {

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    //================ Dashboard Menus ================

    private By appointment =
            By.xpath("//a[.//span[normalize-space()='My Appointments']]");

    private By opd =
            By.xpath("//a[.//span[normalize-space()='OPD']]");

    private By ipd =
            By.xpath("//a[.//span[normalize-space()='IPD']]");

    private By pharmacy =
            By.xpath("//a[.//span[normalize-space()='Pharmacy']]");

    private By pathology =
            By.xpath("//a[.//span[normalize-space()='Pathology']]");

    private By radiology =
            By.xpath("//a[.//span[normalize-space()='Radiology']]");

    private By bloodBank =
            By.xpath("//a[.//span[normalize-space()='Blood Bank']]");

    private By ambulance =
            By.xpath("//a[.//span[normalize-space()='Ambulance']]");

    private By liveConsultation =
            By.xpath("//span[normalize-space()='Live Consultation']");

    private By downloadCenter =
            By.xpath("//a[.//span[normalize-space()='Download Center']]");

    private By survey =
            By.xpath("//span[contains(text(),'Survey')]");

    //============== Logout ==============

    private By profile =
            By.xpath("//img[@alt='Olivier Thomas']");

    private By logout =
            By.xpath("//a[@class='dropdown-item text-danger']");

    //=====================================

    private void click(By locator) {

        WebElement element =
                wait.until(ExpectedConditions.elementToBeClickable(locator));

        element.click();

    }

    private void backToDashboard() {

        driver.navigate().back();

        wait.until(ExpectedConditions.visibilityOfElementLocated(appointment));

    }

    //=====================================

    public void verifyAllMenus() {

        click(appointment);
        wait.until(ExpectedConditions.urlContains("appointment"));
        System.out.println(driver.getCurrentUrl());

        click(opd);
        wait.until(ExpectedConditions.urlContains("profile"));
        System.out.println(driver.getCurrentUrl());

        click(ipd);
        wait.until(ExpectedConditions.urlContains("ipdprofile"));
        System.out.println(driver.getCurrentUrl());

        click(pharmacy);
        wait.until(ExpectedConditions.urlContains("bill"));
        System.out.println(driver.getCurrentUrl());

        click(pathology);
        wait.until(ExpectedConditions.urlContains("search"));
        System.out.println(driver.getCurrentUrl());

        click(radiology);
        wait.until(ExpectedConditions.urlContains("radioreport"));
        System.out.println(driver.getCurrentUrl());

        click(bloodBank);
        wait.until(ExpectedConditions.urlContains("bloodbank"));
        System.out.println(driver.getCurrentUrl());

        click(ambulance);
        wait.until(ExpectedConditions.urlContains("ambulance"));
        System.out.println(driver.getCurrentUrl());

        click(liveConsultation);
        wait.until(ExpectedConditions.urlContains("liveconsult"));
        System.out.println(driver.getCurrentUrl());

        click(downloadCenter);
        wait.until(ExpectedConditions.urlContains("contentlist"));
        System.out.println(driver.getCurrentUrl());

        click(survey);
        wait.until(ExpectedConditions.urlContains("survey"));
        System.out.println(driver.getCurrentUrl());

    }

    //=====================================

    public void logout() {

        click(profile);

        click(logout);

    }

}