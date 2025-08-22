
package com.crm.orgtest;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.crm.generic.fileutility.ExcelUtility;
import com.crm.generic.fileutility.FileUtility;
import com.crm.generic.webdriverutility.JavaUtility;
import com.crm.generic.webdriverutility.WebDriverUtility;
import com.crm.objectrepositoryutility.CreateNewOrganizationPage;
import com.crm.objectrepositoryutility.HomePage;
import com.crm.objectrepositoryutility.LoginPage;
import com.crm.objectrepositoryutility.OrganizationInfoPage;
import com.crm.objectrepositoryutility.OrganizationsPage;

public class DeleteOrgTest {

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

				String orgName = eLib.getDataFromExcel("org", 10, 2) + jLib.getRandomNumber();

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
				wLib.waitForpageToLoad(driver);
				driver.get(URL);
				driver.manage().window().maximize();
				
				LoginPage lp = new LoginPage(driver);
				lp.loginToApp("admin", "admin");
				
				// 2)navigate to org module
				HomePage hp = new HomePage(driver);
				hp.getOrgLink().click();
				
				// 3)create org
				OrganizationsPage cno = new OrganizationsPage(driver);
				cno.getCreateOrgBtn().click();
				
				// 4)enter all details
				CreateNewOrganizationPage cnop = new CreateNewOrganizationPage(driver);
				cnop.createOrg(orgName);
				
				// 5) verify header msg expected result
				OrganizationInfoPage oip = new OrganizationInfoPage(driver);
				String actOrgName = oip.getHeaderMsg().getText();
				if(actOrgName.contains(orgName)) {
					System.out.println("Organization Name is verified == Passed");
				}else {
					System.out.println("Organization Name not is verified == Failed");
				}

				//go back to org page
				hp.getOrgLink().click();
				
				//search for org
				cno.getSearchEdt().sendKeys(orgName);
				wLib.select(cno.getSearchDD(), "Organization Name");
				cno.getSearchBtn().click();
				
				//In dynamic webtable select and delete org
				driver.findElement(By.xpath("//a[text()='"+orgName+"']/../../td[8]/a[2]")).click();
								
				// 6)logout
				hp.logout();
				
				driver.quit();

	}
}
