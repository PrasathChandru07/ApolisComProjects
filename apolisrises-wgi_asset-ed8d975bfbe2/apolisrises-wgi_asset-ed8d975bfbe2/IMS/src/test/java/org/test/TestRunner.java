package org.test;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = {
		"classpath:Features" }, glue = "org.stepDef", monochrome = true, dryRun = false, plugin = { "pretty",
				"json:report\\WGIAssest.html.json", "html:report\\WGIAssest.html",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" }, tags = "@reg")

public class TestRunner {

}