package com.w2a.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.w2a.base.TestBase;

public class TestUtilTimeStamp extends TestBase {

	public static String captureScreenshot(WebDriver driver, String screenshotName) {

	    String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

	    String path = System.getProperty("user.dir")
	            + "\\test-output\\screenshots\\"
	            + screenshotName + "_" + timeStamp + ".png";

	    File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	    File dest = new File(path);

	    dest.getParentFile().mkdirs();

	    try {
	        FileUtils.copyFile(src, dest);
	    } catch (IOException e) {
	        e.printStackTrace();
	    }

	    return path;
	}
}
