package ManageRoles;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.ManageRoles;
import pages.UserManagement;

public class TS_MR_077  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_MR_077";
		testDescription = "Verify the confirmation pop up is displayed while user click on the 'delete' icon";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test() throws Exception {
		ManageRoles o= new ManageRoles(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Automation", "Sample@123");
		Thread.sleep(5000);
		o.VerifyDeleteConfirmationPopup("TestingRole");
	}

}
