package com.TestRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;


@RunWith(Cucumber.class)
@CucumberOptions( features = {"src/test/resources/features/UserRegistration.feature"},
glue = {"StepDefination"}, 
//tags = "@Smoke or @Production                                                                            ",                                     
plugin = {"pretty"}, 
monochrome = true

)

public class TestRunner {
	
	

}
