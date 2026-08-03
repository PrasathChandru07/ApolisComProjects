package com.Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/Features_UserEnd/AnnualCalendar.feature",
    glue = {"com.StepDefinitions","com.Hooks"},
    plugin = {"pretty"}
)
public class AnnualCalendarRunner {
}