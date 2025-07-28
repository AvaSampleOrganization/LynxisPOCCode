package ManageRoles;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.ManageRoles;
import pages.UserManagement;

public class TS_MR_050  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_MR_050";
		testDescription = "Verify whether the user is able to perform the functionalities in Description Field";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test() throws Exception {
		ManageRoles o= new ManageRoles(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Automation", "Sample@123");
		Thread.sleep(3000);
		o.VerifyDescriptionField("description");
	}

}
