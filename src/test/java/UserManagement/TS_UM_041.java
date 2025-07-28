package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_041  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_041";
		testDescription = "Verify whether the entered values are encrypted in \"Password\" and \" \"Confirm Password\" field and on click of eye icon the values are displayed, again on click on eye icon it should be encrypted.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test041() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyPasswordEncryption("John@123","John@123");
	}

}
