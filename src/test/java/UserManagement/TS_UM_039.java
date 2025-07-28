package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_039  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_039";
		testDescription = "Verify whether the user is able to perform the mentioned functionalities in \"Confirm Password\" field.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test039() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyConfirmPasswordField("John@123");
	}

}
