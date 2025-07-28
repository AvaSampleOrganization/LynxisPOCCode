package UserManagement;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.UserManagement;

public class TS_UM_026  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_UM_026";
		testDescription = "Verify whether the mentioned UI will be displayed if the user selects the Local User Account radio button.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test026() throws Exception {
		UserManagement o= new UserManagement(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Automation","Sample@123");
		Thread.sleep(5000);
		o.VerifyLocalUserAccountUI();
		
	}

}
