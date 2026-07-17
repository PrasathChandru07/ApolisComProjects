package org.test_runner;
/*
* 
* TestRunner.java created on 16-07-2026
* 
* @author ID-0968
* 
*/
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src\\test\\resources\\Parkroll_Feature", glue = "org.stepdef", plugin = { "pretty",
		"json:target/cucumber.json", "html:target/cucumber-report/report.html",
		"junit:target/cucumber.xml","com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" }, monochrome = true, dryRun = false, publish = true, tags = "@Signin")
public class TestRunner {
	

}
