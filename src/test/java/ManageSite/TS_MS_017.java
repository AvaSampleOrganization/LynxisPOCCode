package ManageSite;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.ManageRoles;
import pages.ManageSite;
import pages.UserManagement;

public class TS_MS_017  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_MS_017";
		testDescription = "Verify Custom Variables Add Grid UI.";
		category = "Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test() throws Exception {
		ManageSite o= new ManageSite(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("John31", "Sample123");
		Thread.sleep(3000);
		o.isCustomVariablesAddUIGridVerified("TestKey","TestValue");
		
	}

}
