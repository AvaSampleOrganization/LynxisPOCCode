package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_051  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_051";
		testDescription = "Verify whether on clicking the \"Cancel\" button,  the user will be navigated to the 'User Management Grid' page without saving the data.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test051() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyEditCancelFunctionality();
	}

}
