package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_040  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_040";
		testDescription = "Verify whether the mentioned validation displayed when Passowrd  and Confirm Password field value does not match-'Password and confirm password do not match. Please try again.'";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test040() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyConfirmPasswordValidation("John@123","John@127");
	}

}
