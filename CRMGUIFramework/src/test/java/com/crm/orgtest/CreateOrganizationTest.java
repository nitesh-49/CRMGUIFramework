package com.crm.orgtest;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;

public class CreateOrganizationTest {
	public static void main(String[] args) throws IOException {
		// create object
		FileUtility fLib = new FileUtility();
		ExcelUtility eLib = new ExcelUtility();
		JavaUtility jLib = new JavaUtility();

		// read data from property file
		String BROWSER = fLib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");

		// read the test script data from the Excel

		String orgName = eLib.getDataFromExcel("org", 1, 2) + jLib.getRandomNumber();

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

		driver.findElement(By.cssSelector("input[name=\"website\"]")).sendKeys("www.intel.com");
		driver.findElement(By.xpath("//input[@id=\"phone\"]")).sendKeys("985676268");
		driver.findElement(By.id("employees")).sendKeys("50000");
		driver.findElement(By.id("email1")).sendKeys("intelsupport@gmail.com");

		WebElement indEle = driver.findElement(By.name("industry"));
		Select selectIndustry = new Select(indEle);
		selectIndustry.selectByValue("Technology");

		driver.findElement(By.xpath("(//input[@name=\"button\"])[1]")).click();

		// 5) verify header msg expected result
		String headerinfo = driver.findElement(By.xpath("//span[@class=\"dvHeaderText\"]")).getText();
		if (headerinfo.contains(orgName)) {
			System.out.println(orgName + " is created == Pass");
		} else {
			System.out.println(orgName + " is not created == Fail");
			Assert.fail();
		}
		// verify header orgname info expected result
		String actorgName = driver.findElement(By.id("dtlview_Organization Name")).getText();
		if (actorgName.equals(orgName)) {
			System.out.println(orgName + " is created == Pass");
		} else {
			System.out.println(orgName + " is not created == Fail");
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
