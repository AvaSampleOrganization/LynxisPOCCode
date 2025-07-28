package EditSite;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.AddDevice;
import pages.EditSite;
import pages.ManageRoles;
import pages.ManageSite;
import pages.UserManagement;

public class TS_ES_022  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_ES_022";
		testDescription = "Verify Editing the different data and undo in the Configuration grid.";
		category = "Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test() throws Exception {
		EditSite o= new EditSite(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("John31", "Sample123");
		Thread.sleep(3000);
		o.isConfigurationsCrossVerified("TestKey3");
		
	}

}
