package practice.test;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.basetest.BaseClass;
import com.crm.generic.webdriverutility.UtilityClassObject;
//@Listeners(com.crm.listenerutility.ListImpClass.class)
import com.crm.listenerutility.ListImpClass;
public class InvoiceTest extends BaseClass{
	
	@Test
	public void createInvoiceTest() {
		System.out.println("execute createInvoiceTest");
		String actTitle = driver.getTitle();
		Assert.assertEquals(actTitle, "Home");
		ListImpClass.test.log(Status.INFO, "login to app");
		System.out.println("Step-1");
		ListImpClass.test.log(Status.INFO, "step1 to app");
		System.out.println("Step-2");
		ListImpClass.test.log(Status.INFO, "step 2 to app");
		System.out.println("Step-3");
		ListImpClass.test.log(Status.INFO, "step3 to app");
		System.out.println("Step-4");
		ListImpClass.test.log(Status.INFO, "step4 to app");
	}
	@Test
	public void createInvoiceWithContactTest() {
		System.out.println("exceute createInvoiceWithContactTest");
		//to genrate low level log
		UtilityClassObject.getTest().log(Status.INFO, "login to app");
		System.out.println("Step-1");
		UtilityClassObject.getTest().log(Status.INFO, "step1 to app");
		System.out.println("Step-2");
		UtilityClassObject.getTest().log(Status.INFO, "step 2 to app");
		System.out.println("Step-3");
		UtilityClassObject.getTest().log(Status.INFO, "step3 to app");
		System.out.println("Step-4");
		UtilityClassObject.getTest().log(Status.INFO, "step4 to app");
	}

}
