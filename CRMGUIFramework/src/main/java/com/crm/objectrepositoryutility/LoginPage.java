package com.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * @author Nitesh
 * 
 * contains Login page element & business library like login
 * 
 */

public class LoginPage { //1)create a separate java class
						// 2)Object Creation 
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	
	@FindBy(name="user_name")
	private WebElement userName;
	
	@FindBy(name="user_password")
	private WebElement userPassword;
	
	@FindBy(id="submitButton")
	private WebElement loginBtn;
							//3) object initilization
							//4) object encapulation

	public WebElement getUserName() {
		return userName;
	}

	public WebElement getUserPassword() {
		return userPassword;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
				
	//5)object utilization / provide action
	/**
	 * login to application based on username, password arguments
	 * 
	 * @param username
	 * @param password
	 */
	public void loginToApp(String username, String password) {
		driver.manage().window().maximize();
		userName.sendKeys(username);
		userPassword.sendKeys(password);
		loginBtn.click();
	}
}
