package org.testrunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

/*
* 
* Test_Runner.java created on 08-08-2023
* 
* @author ID-0942
* 
*/
@RunWith(Cucumber.class)
@CucumberOptions(features = "src\\test\\resources\\Feature_File", glue = "org.stepdefinition", plugin = { "pretty",
		"json:target/cucumber.json", "html:target/cucumber-report/report.html" }, monochrome = true, dryRun = false, publish = true, tags = "@Login or @Profile")
public class Test_Runner {

}
