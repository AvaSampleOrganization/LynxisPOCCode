package ManageRoles;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.ManageRoles;
import pages.UserManagement;

public class TS_MR_084  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_MR_084";
		testDescription = "Verify whether 'Role Details' is deleted while user click on the \"Yes\" button in the pop up";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test() throws Exception {
		ManageRoles o= new ManageRoles(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Automation", "Sample@123");
		Thread.sleep(5000);
		o.VerifyDeleteYesButtonFunctionality("TestingRole");
	}

}
