package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_035  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_035";
		testDescription = "Verify whether the user is able to perform the mentioned functionalities in 'Password' field.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test035() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyPasswordField("John@123");
	}

}
