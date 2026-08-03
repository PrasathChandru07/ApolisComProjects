package com.w2a.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.w2a.utilities.ExtentManager;

public class CustomListeners implements ITestListener {

	ExtentReports extent = ExtentManager.getInstance();
	ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	//ExtentTest test;

	public void onTestFailedButWithinSuccessPercentage(ITestResult arg0) {
		// TODO Auto-generated method stub

	}

	public void onStart(ITestContext arg0) {
		// TODO Auto-generated method stub

	}

	public void bnTestFailure(ITestResult arg0) {

		System.setProperty("org.uncommons.reportng.escape-output", "false");
		Reporter.log("Capturing Screenshot");
		Reporter.log("<a href=\"C:\\Users\\chand\\Downloads\\sccheck.png\">Screenshot</a>");
		Reporter.log("<br>");
		Reporter.log("<a target=\"_blank\" href=\"C:\\Users\\chand\\Downloads\\sccheck.png\">");
		Reporter.log(
				"<img src=\"C:\\Users\\chand\\Downloads\\sccheck.png\" alt=\"Screenshot\" height=\"200\" width=\"200\"/>");
		Reporter.log("</a>");

	}
	
	@Override
	public void onTestSkipped(ITestResult arg0) {
		// TODO Auto-generated method stub
		//test.skip("Test Skipped");
		test.get().skip("Test Skipped");

	}
	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		//test = extent.createTest(result.getMethod().getMethodName());
		test.set(extent.createTest(result.getMethod().getMethodName()));
		System.out.println("Listener Started");

	}
	@Override
	public void onTestSuccess(ITestResult arg0) {
		// TODO Auto-generated method stub
		//test.pass("Test Passed");
		test.get().pass("Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		//test.fail(result.getThrowable());
		test.get().fail(result.getThrowable());
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}
}
