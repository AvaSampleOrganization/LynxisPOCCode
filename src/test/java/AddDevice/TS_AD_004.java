package AddDevice;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.AddDevice;
import pages.ManageRoles;
import pages.ManageSite;
import pages.UserManagement;

public class TS_AD_004  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_AD_004";
		testDescription = "Verify Add Button is enabled when mandatory data is filled with Data Captured Radio Button selected.";
		category = "Smoke_test";
		testAuthor = "Lathika";
		
	}
	

	@Test
	public void Test() throws Exception {
		AddDevice o= new AddDevice(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("John31", "Sample123");
		Thread.sleep(3000);
		o.isAddButtonDCEnabled("Portal", "TestDevice001", "TestDevice","0001", "0003", "0003", "URL", "John31", "Sample123", "AName", "Class", "009", "InputDevice");
		
	}

}
