package AddDevice;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.AddDevice;
import pages.ManageRoles;
import pages.ManageSite;
import pages.UserManagement;

public class TS_TG_003  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_TG_003";
		testDescription = "Verify Audio Grid Data Creation.";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}
	

	@Test
	public void Test() throws Exception {
		AddDevice o= new AddDevice(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("John31", "Sample123");
		Thread.sleep(3000);
		o.isAudioGridDataCreationVerified("TestDevice001","TestdeviceName","5490");
	}
	
	
}
