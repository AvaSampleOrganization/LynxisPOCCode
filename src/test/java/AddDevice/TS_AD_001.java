package AddDevice;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.AddDevice;
import pages.ManageRoles;
import pages.ManageSite;
import pages.UserManagement;

public class TS_AD_001  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_AD_001";
		testDescription = "Verify the Default Add Device UI";
		category = "Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test() throws Exception {
		AddDevice o= new AddDevice(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Shri123", "Shri@123");
		Thread.sleep(3000);
		o.isAddDeviceUIVerified();
		
	}

}
