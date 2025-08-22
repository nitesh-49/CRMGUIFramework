package practice.test;

import org.testng.annotations.Test;

import com.crm.basetest.BaseClass;
import com.crm.objectrepositoryutility.LoginPage;

/**
 * test class for contact module
 * @author Nitesh
 */
public class SearchContactTest extends BaseClass{
	/**
	 *  Scenerio : login() ==> navigateContact ==> createcontact ==>verify  
	 */

	@Test
	public void searchcontactTest() {
		/* step1 : login to app */
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp("admin", "admin");
	}
}
