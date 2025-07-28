package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_046  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_046";
		testDescription = "Verify whether on click of the 'Edit' icon the user is navigated to 'Edit User' screen.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test046() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyEditIconFunctionality();
	}

}
