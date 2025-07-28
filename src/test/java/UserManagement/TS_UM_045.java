package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_045  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_045";
		testDescription = "Verify whether the following UI is displayed in 'User Management' grid, when records are added.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test045() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyUserManagementPaginationGridUI();
	}

}
