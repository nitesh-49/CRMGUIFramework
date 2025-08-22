package com.crm.contacttest;

import java.io.IOException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;

public class CreateContactWithOrgTest {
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

		String orgName = eLib.getDataFromExcel("contact", 7, 2) + jLib.getRandomNumber();
		String contactLastName = eLib.getDataFromExcel("contact", 7, 3);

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

		// 1)login
		driver.get(URL);
		wLib.waitForpageToLoad(driver);
		driver.manage().window().maximize();

		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		// 2)navigate to org module
		driver.findElement(By.linkText("Organizations")).click();
		// 3)create org
		driver.findElement(By.cssSelector("img[title=\"Create Organization...\"]")).click();
		// 4)enter all details

		driver.findElement(By.cssSelector("input[name= \"accountname\"]")).sendKeys(orgName);
		driver.findElement(By.xpath("(//input[@name=\"button\"])[1]")).click();

		// verify header info orgNmae
		String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (headerInfo.contains(orgName)) {
			System.out.println(orgName + " is verify == Pass");
		} else {
			System.out.println(orgName + " is not verify == Fail");
			Assert.fail();
		}

		// 5)navigate to contact module
		driver.findElement(By.linkText("Contacts")).click();
		// 6)create org
		driver.findElement(By.cssSelector("img[title='Create Contact...']")).click();
		// 7)enter all details

		driver.findElement(By.name("lastname")).sendKeys(contactLastName);
		driver.findElement(By.xpath("//input[@name=\"account_name\"]/following-sibling::img")).click();

		// switch to child window
		wLib.switchTabOnURL(driver, "module=Accounts");

		driver.findElement(By.id("search_txt")).sendKeys(orgName);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[text()='" + orgName + "']")).click(); // dyanamic xpath

		// switch to parent window
		wLib.switchTabOnURL(driver, "module=Contacts");

		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[2]")).click();

		// verify header info contactLastName
		headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		boolean status = headerInfo.contains(contactLastName);
		Assert.assertEquals(status, true);

		// verify header orgName info expected result
		String actOrgName = driver.findElement(By.xpath("//td[@id=\"mouseArea_Organization Name\"]/a")).getText();
		SoftAssert softassert = new SoftAssert();
		softassert.assertEquals(actOrgName, orgName); 

		// 6)logout
		Actions actions = new Actions(driver);
		WebElement logbtnhover = driver.findElement(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]"));
		WebElement logbtn = driver.findElement(By.xpath("//a[normalize-space()='Sign Out']"));
		actions.moveToElement(logbtnhover).click(logbtn).perform();

		driver.quit();

	}
}
