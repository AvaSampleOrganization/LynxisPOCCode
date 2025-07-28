package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_050  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_050";
		testDescription = "Verify whether the 'Update' button remains disabled if no changes are done or user change and redo the same data.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test050() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21","Sample@123");
		Thread.sleep(5000);
		o.VerifyUpdatebuttonDisabled();
	}

}
