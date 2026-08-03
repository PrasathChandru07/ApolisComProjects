package TestRunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
					features = {"src\\test\\resources\\smartHS_Feature"},
					glue = {"com.stepDefinitions", "com.hooks"},
					plugin = {"pretty", "html:target/cucumber-report.html"},
					monochrome = true
		)

public class RunnerTest extends AbstractTestNGCucumberTests{

}
