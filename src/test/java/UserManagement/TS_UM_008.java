package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_008  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_008";
		testDescription = "Verify whether the user is able to close the pop-up by clicking outside the pop-up.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test008() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Automation","Sample@123");
		Thread.sleep(5000);
		o.VerifyReorderChecklistClose();
		
	}

}
