package com.Utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverManager {

	private static WebDriver driver;

	// Initialize Browser
	public static void initializeDriver() {

		String browser = ConfigReader.getProperty("browser");

		if (driver == null) {

			switch (browser.toLowerCase()) {

			case "chrome":

				WebDriverManager.chromedriver().setup();

				ChromeOptions chromeOptions = new ChromeOptions();
				chromeOptions.addArguments("--start-maximized");
				chromeOptions.addArguments("--disable-save-password-bubble");
				chromeOptions.addArguments("--disable-notifications");
				chromeOptions.addArguments("--disable-popup-blocking");
				chromeOptions.addArguments("--disable-infobars");
				chromeOptions.addArguments("--remote-allow-origins=*");

				driver = new ChromeDriver(chromeOptions);
				break;

			case "edge":

				WebDriverManager.edgedriver().setup();

				EdgeOptions edgeOptions = new EdgeOptions();
				edgeOptions.addArguments("--start-maximized");
				edgeOptions.addArguments("--disable-notifications");
				edgeOptions.addArguments("--disable-popup-blocking");

				driver = new EdgeDriver(edgeOptions);
				break;

			case "firefox":

				WebDriverManager.firefoxdriver().setup();

				FirefoxOptions firefoxOptions = new FirefoxOptions();
				firefoxOptions.addArguments("--start-maximized");

				driver = new FirefoxDriver(firefoxOptions);
				driver.manage().window().maximize();
				break;

			default:
				throw new RuntimeException("Invalid browser name in Config.properties : " + browser);
			}

			// Timeouts
			driver.manage().timeouts()
					.implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("implicitWait"))));

			driver.manage().timeouts()
					.pageLoadTimeout(Duration.ofSeconds(Long.parseLong(ConfigReader.getProperty("pageLoadTimeout"))));

			driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));
		}
	}

	// Get Driver
	public static WebDriver getDriver() {

		if (driver == null) {
			initializeDriver();
		}

		return driver;
	}

	// Launch Application
	public static void launchApplication(String url) {
		getDriver().get(url);
	}

	// Quit Browser
	public static void quitDriver() {

		if (driver != null) {
			driver.quit();
			driver = null;
		}
	}
}