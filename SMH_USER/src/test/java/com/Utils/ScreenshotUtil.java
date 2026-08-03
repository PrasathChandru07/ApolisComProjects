package com.Utils;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class ScreenshotUtil {

	public static String captureScreenshot(String fileName) throws IOException {

		String screenshotPath = ConfigReader.getProperty("screenshotPath");

		File folder = new File(screenshotPath);
		if (!folder.exists()) {
			folder.mkdirs();
		}

		// Timestamp format: DDMMYYYY_HHMMSS
		String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss"));

		fileName = fileName.replaceAll("[^a-zA-Z0-9_-]", "_");

		File source = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.FILE);

		String destination = screenshotPath + File.separator + fileName + "_" + timeStamp + ".png";

		FileUtils.copyFile(source, new File(destination));

		System.out.println("Screenshot saved: " + destination);

		return destination;
	}
}