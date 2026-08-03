package com.Hooks;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.Utils.ConfigReader;
import com.Utils.DriverManager;
import com.Utils.ExtentReportManager;
import com.Utils.ExtentTestManager;
import com.Utils.ScreenshotUtil;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.Status;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

	private static ExtentReports extent;
	private LocalDateTime startTime;

	@Before
	public void setup(Scenario scenario) {

		startTime = LocalDateTime.now();

		DriverManager.initializeDriver();
		DriverManager.launchApplication(ConfigReader.getProperty("url"));

		extent = ExtentReportManager.getReport();

		ExtentTestManager.setTest(extent.createTest(scenario.getName()));

		ExtentTestManager.getTest().info("========================================");
		ExtentTestManager.getTest().info("Scenario Started");
		ExtentTestManager.getTest().info("Scenario Name : " + scenario.getName());
		ExtentTestManager.getTest()
				.info("Execution Time : " + startTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")));
		ExtentTestManager.getTest().info("Browser : " + ConfigReader.getProperty("browser"));
		ExtentTestManager.getTest().info("Application URL : " + ConfigReader.getProperty("url"));
		ExtentTestManager.getTest().info("========================================");
	}

	@After
	public void tearDown(Scenario scenario) {

		LocalDateTime endTime = LocalDateTime.now();

		long executionTime = Duration.between(startTime, endTime).toMillis();

		try {

			String timeStamp = endTime.format(DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss"));

			if (scenario.isFailed()) {

				String path = ScreenshotUtil.captureScreenshot(scenario.getName().replaceAll("[^a-zA-Z0-9]", "_"));

				ExtentTestManager.getTest().log(Status.FAIL, "Scenario Status : FAILED");

				ExtentTestManager.getTest().fail("Execution Time : " + executionTime + " ms");

				ExtentTestManager.getTest().addScreenCaptureFromPath(path, "Failure Screenshot - " + timeStamp);

			} else {

				ExtentTestManager.getTest().log(Status.PASS, "Scenario Status : PASSED");

				ExtentTestManager.getTest().pass("Execution Time : " + executionTime + " ms");
			}

			ExtentTestManager.getTest()
					.info("Completed At : " + endTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")));

		} catch (IOException e) {

			ExtentTestManager.getTest().log(Status.WARNING, "Unable to capture screenshot : " + e.getMessage());

		} finally {

			ExtentTestManager.getTest().info("========================================");

			extent.flush();

			DriverManager.quitDriver();

			ExtentTestManager.unload();
		}
	}
}