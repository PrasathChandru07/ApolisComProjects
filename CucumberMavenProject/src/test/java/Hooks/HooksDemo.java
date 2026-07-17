package Hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.Scenario;

public class HooksDemo {
	
	/*@Before("@Smoke")
	public void setup_db() {
		System.out.println("initiate database connection");
		//System.out.println(sc.getName());
	}*/
	
	@Before("@Smoke")
	public void setup_db(Scenario scenario) {
	    System.out.println("initiate database connection");
	    System.out.println(scenario.getName());
	}
	
	@Before()
	public void setup_browser() {
		System.out.println("launch browser");
	}
	
	@BeforeStep
	public void take_screenshot() {
		System.out.println("took screenshot");
	}
	
	@AfterStep
	public void wait_for_sometime() {
		System.out.println("waitting for few minites");
	}
	
	@After(order = 2)
	public void tearDown_browser(Scenario sc) {
		System.out.println("close all the browser");
		System.out.println(sc.getName());
	}
	
	/*@After("@Smoke")
	public void tearDown_database() {
		System.out.println("disconnect from db");
	}*/
	
	@After("@Smoke")
	public void tearDown_database(Scenario scenario) {
	    System.out.println("disconnect from db");
	    System.out.println(scenario.getName());
	}
	
	@After(order = 3)
	public void tearDown() {
		System.out.println("exit from system");
	}


}
