package com.w2a.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

	private static ExtentReports extent;

	public static ExtentReports getInstance() {

		if (extent == null) {

			ExtentSparkReporter spark = new ExtentSparkReporter(
					System.getProperty("user.dir")+"\\test-output\\Extents_Rpo\\ExtentReport.html");

			spark.config().setDocumentTitle("Automation Report");
			spark.config().setReportName("BDD Framework Report");

			extent = new ExtentReports();
			extent.attachReporter(spark);

			extent.setSystemInfo("Tester", "ChandraPrasath");
			extent.setSystemInfo("OS", System.getProperty("os.name"));
			extent.setSystemInfo("Java Version", System.getProperty("java.version"));
		}

		return extent;
	}
}