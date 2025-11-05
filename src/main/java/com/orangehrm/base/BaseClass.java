package com.orangehrm.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseClass {
	protected static Properties prop;
	protected static WebDriver driver;
	@BeforeSuite
	public void loadConfig() throws IOException
	{
		//here we made a proper function to load config file
		prop = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
		prop.load(fis);
	}
	@BeforeMethod
	public void setup() throws IOException {
		System.out.println("Setting up Webdriver for :"+ this.getClass().getSimpleName());
		launchBrowser();
		configureBrowser();
		staticWait(5);

		
	}
	private void launchBrowser()
	{
		// Initialize the WebDriver based on browser defined in config.properties file
				String browser = prop.getProperty("browser");
				if (browser.equalsIgnoreCase("chrome")) {
					driver = new ChromeDriver();
				} else if (browser.equalsIgnoreCase("firefox")) {
					driver = new FirefoxDriver();
				} else if (browser.equalsIgnoreCase("edge")) {
					driver = new EdgeDriver();
				} else {
					throw new IllegalArgumentException("Browser not supported:" + browser);
				}
				
	}
	/*this is to configure browser settings such as implicit wait, maximize the browser and navigate to the url*/
	private void configureBrowser()
	{
		// Implicit wait//global wait. It will be there throughout the session.
		int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));// here we are fetching implicit wait from
																				// config file. it will come as string
																				// so we are converting it to integer
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
		// maximize the browser
		driver.manage().window().maximize();
		// navigate to url
		try {
			driver.get(prop.getProperty("url_base"));
		} catch (Exception e) {
			System.out.println("failed to Navigate to the URL: "+e.getMessage());
		}
	//	driver.switchTo().newWindow(WindowType.TAB);
	//	driver.get(prop.getProperty("google"));
	}

	@AfterMethod
	public void teardown() {//this method is for closing the browser once our testing is done
		if (driver != null) {
			try {
				driver.quit();
			} catch (Exception e) {
				System.out.println("Unable to quit the driver"+e.getMessage());
			}//quit will close all the sessions. eg if webdriver opens one tab and then open another tab then close will close only the 2nd tab but quit will close all the tabs. Like all the browser whether new or old
			
		}
	}
	public void staticWait(int seconds)
	{
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
	}

}
