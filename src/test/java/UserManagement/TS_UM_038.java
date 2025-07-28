package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_038  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_038";
		testDescription = "Verify whether the mentioned validation displayed when password criteria is not met - 'Enter a password that meets the criteria in the info icon.'";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test038() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyInvalidPasswordValidation("123");
	}

}
