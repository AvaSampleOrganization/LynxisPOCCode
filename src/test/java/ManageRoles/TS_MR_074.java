package ManageRoles;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.ManageRoles;
import pages.UserManagement;

public class TS_MR_074  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_MR_074";
		testDescription = "Verify whether on click of the filter icon, the Advanced Filter pop-up will be displayed with the mentioned UI.";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test() throws Exception {
		ManageRoles o= new ManageRoles(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Automation", "Sample@123");
		Thread.sleep(5000);
		o.VerifyUpdateButtonisClickable("TestUpdateButton");
	}

}
