package com.crm.pom.orgtest;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class CreateOrganizationTestWithIndustry {
	public static void main(String[] args) throws IOException {
		// create object
		FileUtility fLib = new FileUtility();
		ExcelUtility eLib = new ExcelUtility();
		JavaUtility jLib = new JavaUtility();
		WebDriverUtility wLib = new WebDriverUtility();

		// read data from property file
		String BROWSER = fLib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");

		// read the test script data from the Excel

		String orgName = eLib.getDataFromExcel("org", 4, 2) + jLib.getRandomNumber();
		String industry = eLib.getDataFromExcel("org", 4, 3);
		String type = eLib.getDataFromExcel("org", 4, 4);

		WebDriver driver;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}

		driver.get(URL);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		// 1)login
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		// 2)navigate to org module
		driver.findElement(By.linkText("Organizations")).click();
		// 3)create org
		driver.findElement(By.cssSelector("img[title=\"Create Organization...\"]")).click();
		// 4)enter all details
		// String orgnamed = "Flipkart1";
		driver.findElement(By.cssSelector("input[name= \"accountname\"]")).sendKeys(orgName);

		WebElement indEle = driver.findElement(By.name("industry"));
		wLib.select(indEle, industry);

		WebElement typeEle = driver.findElement(By.name("accounttype"));
		wLib.select(typeEle, type);

		driver.findElement(By.xpath("(//input[@name=\"button\"])[1]")).click();

		// verify header industry and type info expected result
		String actindName = driver.findElement(By.id("dtlview_Industry")).getText();
		if (actindName.equals(industry)) {
			System.out.println(industry + " is verify == Pass");
		} else {
			System.out.println(industry + " is not verify == Fail");
			Assert.fail();
		}

		String acttypeName = driver.findElement(By.id("dtlview_Type")).getText();
		if (acttypeName.equals(type)) {
			System.out.println(type + " is verify == Pass");
		} else {
			System.out.println(type + " is not verify == Fail");
			Assert.fail();
		}

		// 6)logout
		Actions actions = new Actions(driver);
		WebElement logbtnhover = driver.findElement(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]"));
		WebElement logbtn = driver.findElement(By.xpath("//a[normalize-space()='Sign Out']"));
		actions.moveToElement(logbtnhover).click(logbtn).perform();

		driver.quit();

	}
}
