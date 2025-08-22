package com.crm.contacttest;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;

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

public class CreateContactTest {
	public static void main(String[] args) throws IOException {
		// create object
		FileUtility fLib = new FileUtility();
		ExcelUtility eLib = new ExcelUtility();

		// read data from property file
		String BROWSER = fLib.getDataFromPropertiesFile("browser");
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");

		// generate random number
		Random random = new Random();
		int randomInt = random.nextInt(1000);

		// read the test script data from the Excel

		String lastName = eLib.getDataFromExcel("contact", 1, 2) + randomInt;

		WebDriver driver = null;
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
		driver.findElement(By.linkText("Contacts")).click();
		// 3)create org
		driver.findElement(By.cssSelector("img[title='Create Contact...']")).click();
		// 4)enter all details

		driver.findElement(By.name("lastname")).sendKeys(lastName);
		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[2]")).click();

		// verify header lastname
		String actlastName = driver.findElement(By.id("dtlview_Last Name")).getText();
		Assert.assertEquals(actlastName, lastName);

		// 6)logout
		Actions actions = new Actions(driver);
		WebElement logbtnhover = driver.findElement(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]"));
		WebElement logbtn = driver.findElement(By.xpath("//a[normalize-space()='Sign Out']"));
		actions.moveToElement(logbtnhover).click(logbtn).perform();

		driver.quit();

	}
}
