package ManageRoles;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.ManageRoles;
import pages.UserManagement;

public class TS_MR_079  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_MR_079";
		testDescription = "Verify whether the following details displayed in the network tab\r\n"
				+ "	 * after successful deletion of Role- 1.The status will be success and the code\r\n"
				+ "	 * should be 200. 2.The message \"User details fetched successfully\" will be\r\n"
				+ "	 * displayed. 3.The response time is within 0.3 - 4 seconds";
		category = "Non_Smoke_test";
		testAuthor = "Lathika";

	}


	@Test
	public void Test() throws Exception {
		ManageRoles o= new ManageRoles(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Automation", "Sample@123");
		Thread.sleep(5000);
		o.VerifyNetworkTab200("Super Admins");
	}

}
