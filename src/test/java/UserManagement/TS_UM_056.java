package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_056  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_056";
		testDescription = "Verify whether the user can sort the 'User Management' and records through sort options and functionalities, when more than one record is added.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test056() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyUserManagementSorting();
	}

}
