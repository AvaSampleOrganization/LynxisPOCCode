package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_055  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_055";
		testDescription = "Verify whether on click of delete icon for a user not associated with any group, the user is deleted and toaster will be displayed with respective verbiage- 'The user has been successfully deleted and can be restored later in the filter.' for 3 seconds.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test055() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyDeleteToast("Test User");
	}

}
