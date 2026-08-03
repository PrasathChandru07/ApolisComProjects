package TestRunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
					features = {"src\\test\\resources\\smartHS_Feature\\Dashboard.feature"},
					glue = {"com.stepDefinitions", "com.hooks"},
					plugin = {"pretty", "html:target/cucumber-report.html",
							"json:target/cucumber.json"},
					monochrome = true
		)

public class RunnerTest extends AbstractTestNGCucumberTests{

}
