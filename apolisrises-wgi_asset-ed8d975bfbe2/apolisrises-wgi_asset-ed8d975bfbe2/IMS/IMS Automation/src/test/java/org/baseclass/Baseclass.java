package org.baseclass;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Random;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Baseclass extends DataDriven{
	public static WebDriver driver;

	public static WebDriver browserLaunch(String browserName) throws Exception {
		try {
			if (browserName.equalsIgnoreCase("chrome")) {
				System.setProperty("webdriver.chrome.driver",
						System.getProperty("user.dir") + "\\Driver\\chromedriver.exe");
				driver = new ChromeDriver();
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
			throw new Exception(e);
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

	
//	  public void selectByIndex(WebElement element, int i, String options) throws Exception { 
//		  
//		  try { Select s = new Select(element); 
//		  if (s.equals(options)) 
//		 {s.selectByValue("value); }
//		  
//		  else if (s.equals(i)) {
//	  
//	  } s.selectByIndex(i); } catch (Exception e) { e.printStackTrace(); throw new
//	  Exception("Unable to select the option from dropdown"); } }
//	  
//	  public void selectByValue(WebElement element, String value) throws Exception
//	  { try { Select s = new Select(element); } catch (Exception e) {
//	  e.printStackTrace(); throw new
//	  Exception("Unable to select the option from dropdown"); } }
//	  
//	  public void selectByVisibleText(WebElement element, String value) throws
//	 Exception { try { Select s = new Select(element);
//	 s.selectByVisibleText(value); } catch (Exception e) { e.printStackTrace();
//	 throw new Exception("Unable to select the option from dropdown"); } }
	 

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
			;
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
	public static void jsClick(WebElement element) {
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click()", element);
	}
	public static void navigateBack() {
				
		driver.navigate().back();

	}

	public static void jsElementClick(String xpath) {

		WebDriverWait wait = new WebDriverWait(driver, 10);

		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	}
	
	public static boolean isDisplayed(WebElement element) {

		return element.isDisplayed();

	}
	public static void closeBrowser() {
		driver.quit();

	}
	
	public void Select_DrpDwn(WebElement Ele,String Value) throws Exception {
		elementClick(Ele);
		Thread.sleep(1000);
		WebElement Val =driver.findElement(By.xpath("//span[text()='"+Value+"']"));
		elementClick(Val);
		Thread.sleep(1000);
		
		
		
	}
	
	public static int randomNumber() {
		int number=0;
		Random rand = new Random();
		number = rand.nextInt(100000);
		return number;
	}
	
	public static void normalwait(int time) {
	try {
		Thread.sleep(time);
	}
	catch (Exception e) {
		
		e.printStackTrace();
	}
	}
	
	public boolean isFileDownloaded(String downloadPath, String fileName) {
		boolean flag = false;
	    File dir = new File(downloadPath);
	    File[] dir_contents = dir.listFiles();
	  	    
	    for (int i = 0; i < dir_contents.length; i++) {
	        if (dir_contents[i].getName().contains(fileName))
	            return flag=true;
	            }

	    return flag;
	}
	
	public void screenShot() throws Exception {

		try {
			Thread.sleep(2000);
			TakesScreenshot screenshot = (TakesScreenshot) driver;

			DateFormat dF = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
			Date d = new Date();

			File s = screenshot.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(s, new File(System.getProperty("user.dir") + "\\Screenshots\\WGIAssest"
					+ dF.toString() + d.toString().replace(":", "_") + ".png"));

		} catch (Exception e) {
			e.printStackTrace();

			throw new Exception("Unable to take screenshot");
		}

	}
	
}
	
