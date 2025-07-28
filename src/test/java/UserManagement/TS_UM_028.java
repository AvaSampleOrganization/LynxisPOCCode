package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_028  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_028";
		testDescription = "Verify whether the user is able to perform the mentioned functionalities in 'Middle Name' field.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test028() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Automation","Sample@123");
		Thread.sleep(5000);
		o.VerifyMiddleNameField();
	}

}
