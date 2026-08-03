package com.hooks;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.utils.DriverManager;
import com.utils.ExtentManager;
import com.utils.ScreenshotUtil;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    private WebDriver driver;

    private static ExtentReports extent = ExtentManager.getInstance();

    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Before
    public void setup(Scenario scenario) {

        // Launch Browser
        driver = DriverManager.getDriver();

        // Don't open URL here

        // Create Extent Test
        test.set(extent.createTest(scenario.getName()));

        test.get().info("Browser Launched");
        test.get().info("Login Successful");
    }

    @After
    public void tearDown(Scenario scenario) {

        try {

            if (scenario.isFailed()) {

                String screenshotPath =
                        ScreenshotUtil.capture(driver, scenario.getName());

                test.get()
                    .fail("Scenario Failed")
                    .addScreenCaptureFromPath(screenshotPath);

            } else {

                test.get().pass("Scenario Passed");

            }

        } catch (Exception e) {

            test.get().warning(e.getMessage());

        } finally {

            DriverManager.quitBrowser();

            extent.flush();
        }

    }

}