package practice.test;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.crm.basetest.BaseClass;
//@Listeners(com.crm.listenerutility.ListImpClass.class)
public class ActivateSIMCard extends BaseClass{
	
	@Test(retryAnalyzer = com.crm.listenerutility.RetryListnerImp.class)
	public void activateSIMCard() {
		System.out.println("execute createInvoiceTest");
		String actTitle = driver.getTitle();
		Assert.assertEquals(actTitle, "Login");
		System.out.println("Step-1");
		System.out.println("Step-2");
		System.out.println("Step-3");
		System.out.println("Step-4");
	}
	
}
