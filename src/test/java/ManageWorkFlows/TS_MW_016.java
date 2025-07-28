package ManageWorkFlows;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.ManageRoles;
import pages.ManageSite;
import pages.ManageWorkFlows;
import pages.UserManagement;

public class TS_MW_016  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_MW_016";
		testDescription = "Verify whether the mentioned UI elements is displayed on clicking the + Add new workflow button\r\n"
				+ "1. Title: Add New Work Flow\r\n"
				+ "*Work Flow Name - INF,MND,Place holder as Enter workflow name\r\n"
				+ "*Label - INF,OPT, placeholder as Enter label\r\n"
				+ "*Description - INF,OPT, Place holder as Enter Description\r\n"
				+ "2. Close icon\r\n"
				+ "3. Cancel- Button\r\n"
				+ "4. Next-Button in disable mode\r\n";
		category = "Smoke_test";
		testAuthor = "Lathika";
		
	}
	
	@Test
	public void Test() throws Exception {
		ManageWorkFlows o= new ManageWorkFlows(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample123");
		Thread.sleep(3000);
		o.isAddNewWorkFlowUIVerification();
	}

}
