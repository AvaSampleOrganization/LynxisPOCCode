package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_032  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_032";
		testDescription = "Verify whether the following validations are handeled for Email field on mentioned conditions.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test032() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Automation","Sample@123");
		Thread.sleep(5000);
		o.VerifyEmailValidations("John","Wick","John","JohnWick","JohnWick@gmail.com","John@123","John@123","username@.com","abcd@gmail.com", "a@gmail.com", "nirmal@gmail.com");
	}

}
