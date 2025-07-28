package ManageRoles;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.ManageRoles;
import pages.UserManagement;

public class TS_MR_072  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_MR_072";
		testDescription = "Verify whether the user navigated back to the Manage Role grid without saving the data by clicking the Cancel Button";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test() throws Exception {
		ManageRoles o= new ManageRoles(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Automation", "Sample@123");
		Thread.sleep(3000);
		o.VerifyCancelButtonFunctionality("CancelTestRole");
	}

}
