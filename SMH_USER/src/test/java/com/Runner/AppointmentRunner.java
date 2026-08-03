package com.Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/Features_UserEnd/Appointment.feature",
    glue = {"com.StepDefinitions", "com.Hooks"},
    plugin = {
        "pretty",
        "html:target/cucumber-reports/AppointmentReport.html",
        "json:target/cucumber-reports/AppointmentReport.json"
    },
    monochrome = true
)
public class AppointmentRunner {

}