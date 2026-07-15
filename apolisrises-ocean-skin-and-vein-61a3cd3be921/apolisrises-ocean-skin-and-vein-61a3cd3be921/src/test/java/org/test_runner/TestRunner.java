package org.test_runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src\\test\\resources\\Feature", glue = "org.stepdef", tags = "@reg", plugin = { "pretty",
		"json:target/cucumber.json", "html:target/cucumber-report/report.html", "junit:target/cucumber.xml",
		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" }, monochrome = true, dryRun = false, publish = true)
public class TestRunner {

}
