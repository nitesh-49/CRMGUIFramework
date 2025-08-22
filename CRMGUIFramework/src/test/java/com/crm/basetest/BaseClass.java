package com.crm.basetest;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.UtilityClassObject;
import com.crm.generic.webdriverutility.WebDriverUtility;
import com.crm.listenerutility.ListImpClass;

public class BaseClass {
	// create object
			public FileUtility fLib = new FileUtility();
			public ExcelUtility eLib = new ExcelUtility();
			public JavaUtility jLib = new JavaUtility();
			public WebDriverUtility wLib = new WebDriverUtility();
			public WebDriver driver;
			public static WebDriver sdriver;
			
			@BeforeSuite
			public void configBS() {
				System.out.println("====Connect to DB====");
			}
			
			@BeforeClass
			public void configBC() throws IOException {
				System.out.println("===Launch the Browser");
				String BROWSER = fLib.getDataFromPropertiesFile("browser");
				
				if (BROWSER.equals("chrome")) {
					driver = new ChromeDriver();
				} else if (BROWSER.equals("firefox")) {
					driver = new FirefoxDriver();
				} else if (BROWSER.equals("edge")) {
					driver = new EdgeDriver();
				} else {
					driver = new ChromeDriver();
				}
				sdriver = driver;
				UtilityClassObject.setDriver(driver);
			}
			
			@BeforeMethod
			public void configBM() throws IOException {
				System.out.println("===login===");
				String URL = fLib.getDataFromPropertiesFile("url");
				String USERNAME = fLib.getDataFromPropertiesFile("username");
				String PASSWORD = fLib.getDataFromPropertiesFile("password");
				driver.get(URL);
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
				// 1)login
				driver.findElement(By.name("user_name")).sendKeys(USERNAME);
				driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
				driver.findElement(By.id("submitButton")).click();
				ListImpClass.test.log(Status.INFO, "login to app");
			}
			
			@AfterMethod
			public void configAM() {
				// 6)logout
				System.out.println("===logout===");
				Actions actions = new Actions(driver);
				WebElement logbtnhover = driver.findElement(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]"));
				WebElement logbtn = driver.findElement(By.xpath("//a[normalize-space()='Sign Out']"));
				actions.moveToElement(logbtnhover).click(logbtn).perform();
			}
			
			@AfterClass
			public void configAC() {
				System.out.println("==== close the Browser ====");
				driver.quit();
			}
			
			public void configAS() {
				System.out.println("===close DB Connection ===");
				
			}
			
}
