package ManageSite;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.ManageRoles;
import pages.ManageSite;
import pages.UserManagement;

public class TS_MS_006  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_MS_006";
		testDescription = "Verify Reorder Options and UI.";
		category = "Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test() throws Exception {
		ManageSite o= new ManageSite(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("John31", "Sample123");
		Thread.sleep(3000);
		o.isReorderOptionsVerified();
		
	}

}
