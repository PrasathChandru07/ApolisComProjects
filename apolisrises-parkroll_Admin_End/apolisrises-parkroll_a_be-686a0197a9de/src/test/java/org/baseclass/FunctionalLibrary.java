package org.baseclass;

/*
* 
* FunctionalLibrary.java created on 08-08-2023
* 
* @author ID-0942
* 
*/

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;

public class FunctionalLibrary extends DataDriven{
	public static WebDriver driver;
	

	public static WebDriver browserLaunch(String browserName) throws Exception {
		try {
			if (browserName.equalsIgnoreCase("chrome")) {
				System.setProperty("webdriver.chrome.driver",
						System.getProperty("user.dir") + "\\Driver\\chromedriver.exe");
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--remote-allow-origins=*");
				driver = new ChromeDriver(options);
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			}

			else if (browserName.equalsIgnoreCase("firefox")) {
				System.setProperty("webdriver.gecko.driver",
						System.getProperty("user.dir") + "\\Driver\\geckodriver.exe");
				driver = new FirefoxDriver();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			} else {
				throw new Exception("Is not a valid browser");

			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("unable to launch chrome");
		}
		return driver;
	}

	public static WebDriver BrowserL() {

		try {
			WebDriverManager.chromedriver().setup();

			driver = new ChromeDriver();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return driver;

	}

	public static void launchURL(String url) throws Exception {
		try {
			driver.get(url);
			driver.manage().window().maximize();
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("URL is incorrect");
		}
	}

	public static void elementClick(WebElement element) throws Exception {
		try {
			element.click();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Element is not clickable");
		}
	}

	public static void elementClear(WebElement element) throws Exception {
		try {
			element.clear();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to clear the text in the webelement");
		}
	}

	public static void elementSendKeys(WebElement element, String value) throws Exception {
		try {
			element.sendKeys(value);
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to send keys to the webelement");
		}
	}

	public static String getElementText(WebElement element) throws Exception {
		try {
			String text = element.getText();
			return text;
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to get the text from the webelement");
		}
	}

	public static String getElementAttribute(WebElement element, String value) throws Exception {
		try {
			String attribute = element.getAttribute(value);
			return attribute;
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to get the text from the webelement");
		}
	}

	// public void selectByIndex(WebElement element, int i, String options) throws
	// Exception {
	//
	// try { Select s = new Select(element);
	// if (s.equals(options))
	// {s.selectByValue("value); }
	//
	// else if (s.equals(i)) {
	//
	// } s.selectByIndex(i); } catch (Exception e) { e.printStackTrace(); throw new
	// Exception("Unable to select the option from dropdown"); } }
	//
	// public void selectByValue(WebElement element, String value) throws Exception
	// { try { Select s = new Select(element); } catch (Exception e) {
	// e.printStackTrace(); throw new
	// Exception("Unable to select the option from dropdown"); } }
	//
	// public void selectByVisibleText(WebElement element, String value) throws
	// Exception { try { Select s = new Select(element);
	// s.selectByVisibleText(value); } catch (Exception e) { e.printStackTrace();
	// throw new Exception("Unable to select the option from dropdown"); } }

	public static void normalwait(int time) {
		try {
			Thread.sleep(time);
		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public static void selectDropDown(WebElement element, String options, String value) {

		Select sc = new Select(element);
		if (options.equals("value")) {
			sc.selectByValue(value);
		} else if (options.equals("index")) {
			sc.selectByIndex(Integer.parseInt(value));
		} else if (options.equals("visibletext")) {
			sc.selectByVisibleText(value);
		}

	}

	public static void moveToElement(WebElement element) throws Exception {
		try {
			Actions a = new Actions(driver);
			a.moveToElement(element).build().perform();

		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to move to the webelement");
		}
	}

	public static void actionClickElement(WebElement element) throws Exception {
		try {
			Actions a = new Actions(driver);
			a.click(element).build().perform();
			;
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to click to the webelement");
		}
	}

	public static void actionSendKeysElement(WebElement element, String value) throws Exception {
		try {
			Actions a = new Actions(driver);
			a.sendKeys(element, value);
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to send text to the webelement");
		}
	}

	public static void dragAndDrop(WebElement source, WebElement target) throws Exception {
		try {
			Actions a = new Actions(driver);
			a.dragAndDrop(source, target).build().perform();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to send text to the webelement");
		}
	}

	public static void doubleClickElement(WebElement element) throws Exception {
		try {
			Actions a = new Actions(driver);
			a.doubleClick(element).build().perform();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to move to the webelement");
		}
	}

	public static void contextClickElement(WebElement element) throws Exception {
		try {
			Actions a = new Actions(driver);
			a.contextClick(element).build().perform();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to move to the webelement");
		}
	}

	public static void waitUntilElementVisibility(WebElement element) throws Exception {
		try {
			WebDriverWait w = new WebDriverWait(driver, 30);
			w.until(ExpectedConditions.visibilityOf(element));
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Element is not visible");
		}
	}

	public static void waitUntilAlertPresent() throws Exception {
		try {
			WebDriverWait w = new WebDriverWait(driver, 20);
			w.until(ExpectedConditions.alertIsPresent());
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Alert is not present");
		}
	}

	public static void acceptAlert() throws Exception {
		try {
			Alert a = driver.switchTo().alert();
			a.accept();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to accept the alert");
		}
	}

	public static void dismissAlert() throws Exception {
		try {
			Alert a = driver.switchTo().alert();
			a.dismiss();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to dismiss the alert");
		}
	}

	public static void sendKeysToAlert(String value) throws Exception {
		try {
			Alert a = driver.switchTo().alert();
			a.sendKeys(value);
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to send keys to the alert");
		}
	}

	public WebElement findbyId(String id) throws Exception {

		try {
			WebElement element = driver.findElement(By.id(id));
			return element;
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to locate Element by id");
		}

	}

	public WebElement findbyName(String name) throws Exception {

		try {
			WebElement element = driver.findElement(By.name(name));
			return element;
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to locate Element by Name");
		}

	}

	public WebElement findbyClassName(String classname) throws Exception {

		try {
			WebElement element = driver.findElement(By.className(classname));
			return element;
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to locate Element by ClassName");
		}

	}

	public WebElement findbyXpath(String xpath) throws Exception {

		try {
			WebElement element = driver.findElement(By.xpath(xpath));
			return element;
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to locate Element by Xpath");
		}

	}

	public static void jsClick(WebElement element) throws Exception {

		try {
			JavascriptExecutor executor = (JavascriptExecutor) driver;
			executor.executeScript("arguments[0].click()", element);

		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to click the element using javascript");
		}

	}

	public static void navigateBack() throws Exception {

		try {

			driver.navigate().back();

		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to navigate back");
		}

	}

	public static void jsElementClick(String xpath) throws Exception {

		try {

			WebDriverWait wait = new WebDriverWait(driver, 30);

			WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
			JavascriptExecutor executor = (JavascriptExecutor) driver;
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to click element by java script");
		}

	}

	public void iframeCount(String tagname) {

		try {

			List<WebElement> elements = driver.findElements(By.tagName(tagname));
			int count = elements.size();

		} catch (Exception e) {

			e.printStackTrace();
		}

	}

	public void switchToFrame(int index) {

		try {

			driver.switchTo().frame(index);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void defaultContent() {

		try {

			driver.switchTo().defaultContent();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void screenShot() throws Exception {

		try {
			normalwait(5000);
			TakesScreenshot screenshot = (TakesScreenshot) driver;

			DateFormat dF = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
			Date d = new Date();

			File s = screenshot.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(s, new File(System.getProperty("user.dir") + "\\Screenshot\\Parcnroll"
					+ dF.toString() + d.toString().replace(":", "_") + ".png"));

		} catch (Exception e) {
			e.printStackTrace();

			throw new Exception("Unable to take screenshot");
		}

	}

	public void assertEqTitle(String expected) throws Exception {

		try {
			String actualTitle = driver.getTitle();
			System.out.println(actualTitle);
			String expectedTitle = expected;
			assertEquals(expectedTitle, actualTitle);

		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("unable to check with assert");
		}
	}

	public void quitBrowser() throws Exception {

		try {

			driver.quit();

		} catch (Exception e) {
			e.printStackTrace();

			throw new Exception("Unable to close the browser");
		}

	}

	public void takeScreenShot() throws Exception {

		try {

			DateFormat dF = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
			Date d = new Date();

			Screenshot s = new AShot().shootingStrategy(ShootingStrategies.viewportPasting(2000))
					.takeScreenshot(driver);

			ImageIO.write(s.getImage(), "png", new File(System.getProperty("user.dir")
					+ "\\Screenshot\\Parkroll" + dF.toString() + d.toString().replace(":", "_") + ".png"));

		} catch (Exception e) {
			e.printStackTrace();

			throw new Exception("Unable to take screenshot");
		}
	}

	public void fullscreenShot() throws Exception {

		try {

//			DateFormat dF = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
//			Date d = new Date();
			Screenshot screenshot = new AShot().takeScreenshot(driver);
			
			ImageIO.write(screenshot.getImage(), "PNG", new File("full_page_screenshot.png"));
//			Screenshot screenshot = new AShot().takeScreenshot(driver, driver.findElement(By.xpath(xpath)));

//			ImageIO.write(screenshot.getImage(), "PNG",
//					new File("C:\\Users\\Apolis\\eclipse-workspace\\Ocean_Skin_and_Vein\\blogsuccess.png"));

		} catch (Exception e) {
			e.printStackTrace();

			throw new Exception("Unable to take screenshot");
		}

	}

	public void assertEqual(String actual, String expected, String message) {

		if (actual.equals(expected)) {
			System.out.println("PASS: " + message);
		} else {
			System.out.println("FAIL: " + message);
			System.out.println("Expected: " + expected);
			System.out.println("Actual: " + actual);
		}
	}
	
	public void consoleExport(String Path, String actualMessage ) {

		try {

			PrintStream ps = new PrintStream(Path);
			System.setOut(ps);
			ps.print(actualMessage);

		} catch (FileNotFoundException e) {
			System.out.println(e);
		}
		
	}
	
	public void consoleExportupdate(String actualMessage) {

		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		    String fileName = "Frequently Asked Questions" + timestamp + ".txt";
		    
		    try {
		        PrintStream ps = new PrintStream(fileName);
		        System.setOut(ps);
		        ps.print(actualMessage);
		    } catch (FileNotFoundException e) {
		        e.printStackTrace();
		    }
		
	}
	
	public void consoleExportall() {

		try {

			PrintStream ps = new PrintStream("D:\\demo.txt");
			System.setOut(ps);

		} catch (FileNotFoundException e) {
			System.out.println(e);
		}
		
	}
	
	public void gettitlelogin() {
		
		
		if (driver.getTitle().equals("Find your best parking spots with better rates- ParkRoll")) {
	        System.out.println("Login successful!");
	    } else {
	        System.out.println("Login failed!");
	    }

	}
	
	public void gettitle() {
		
		String title = driver.getTitle();
		System.out.println(title);

	}
	
	public void Select_DrpDwn(WebElement Ele,String Value) throws Exception {
		
		Thread.sleep(3000);
		elementClick(Ele);
		
		Thread.sleep(1000);
		WebElement Val =driver.findElement(By.xpath("//span[text()='"+Value+"']"));
		elementClick(Val);
		Thread.sleep(1000);
	
		
		
		
	}
	
	

//	public void updatedoc() {
//		
//		String filePath = "D:\\demo.txt";
//        String newText = "This is the updated text.";
//
//        try {
//            // Open the file in append mode
//            FileWriter fileWriter = new FileWriter(filePath, true);
//            PrintWriter printWriter = new PrintWriter(fileWriter);
//
//            // Write the new text to the file
//            printWriter.println(newText);
//
//            // Close the resources
//            printWriter.close();
//            fileWriter.close();
//
//            System.out.println("Text document updated successfully.");
//
//        } catch (IOException e) {
//            System.out.println("An error occurred: " + e);
//        }
//
//	}

	public void popupVerify(WebElement element) {
			    
	    WebDriverWait wait = new WebDriverWait(driver, 10);

	    if (wait.until(ExpectedConditions.visibilityOf(element)) != null) {
	        Assert.assertTrue(element.isDisplayed());
	        System.out.println("Success Msg Is Displayed As Expected");
	    } else {
	        System.out.println("Element was not visible within the specified time.");
	    }
	}

	public void drpdwn(WebElement element, String string) {
		
		try {
			
			normalwait(3000);
			Select select = new Select(element);
			String option = string;
			select.selectByValue(option);
			
		} catch (Exception e) {

			System.out.println("Unable to select dropdown");
		}
		

	}

}
