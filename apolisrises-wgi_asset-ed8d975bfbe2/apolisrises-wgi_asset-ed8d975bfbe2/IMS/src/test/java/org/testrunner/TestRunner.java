package org.testrunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = { "classpath:Feature" }, glue = "org.stepDef", monochrome = false, dryRun = true, plugin = {
		
	 }, tags = "@reg4")

public class TestRunner {

}
