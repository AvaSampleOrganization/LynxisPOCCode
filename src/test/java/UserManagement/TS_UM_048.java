package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_048  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_048";
		testDescription = "Verify whether on click on the back icon user is naviagted to the User Management screen, without saving any data.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test048() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyEditBackIcon("BackTestUser");
	}

}
