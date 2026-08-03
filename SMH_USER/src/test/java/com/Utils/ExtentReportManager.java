package com.Utils;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

	private static ExtentReports extent;

	public static ExtentReports getReport() {

		if (extent == null) {

			// Create Reports folder if it doesn't exist
			File reportDir = new File(ConfigReader.getProperty("reportPath"));
			if (!reportDir.exists()) {
				reportDir.mkdirs();
			}

			String reportPath = ConfigReader.getProperty("reportPath") + File.separator + "ExtentReport.html";

			ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

			// Report Configuration
			spark.config().setDocumentTitle("Smart Hospital Automation Report");
			spark.config().setReportName("Smart Hospital Frontend Automation");
			spark.config().setTimeStampFormat("dd-MM-yyyy HH:mm:ss");

			extent = new ExtentReports();
			extent.attachReporter(spark);

			// System Information
			extent.setSystemInfo("Project Name", "Smart Hospital Frontend");
			extent.setSystemInfo("Module", "Frontend UI Automation");
			extent.setSystemInfo("Tester", "Chandra Prasath");
			extent.setSystemInfo("Organization", "FreeLancer");
			extent.setSystemInfo("Environment", "QA");
			extent.setSystemInfo("Browser", ConfigReader.getProperty("browser"));
			extent.setSystemInfo("Application URL", ConfigReader.getProperty("url"));
			extent.setSystemInfo("Operating System", System.getProperty("os.name"));
			extent.setSystemInfo("OS Version", System.getProperty("os.version"));
			extent.setSystemInfo("Java Version", System.getProperty("java.version"));
			extent.setSystemInfo("User", System.getProperty("user.name"));

			// Optional (update if needed)
			extent.setSystemInfo("Automation Tool", "Selenium WebDriver");
			extent.setSystemInfo("Framework", "Cucumber BDD + JUnit");
			extent.setSystemInfo("Build Tool", "Maven");
		}

		return extent;
	}
}