package AddDevice;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.AddDevice;
import pages.ManageRoles;
import pages.ManageSite;
import pages.UserManagement;

public class TS_AD_008  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_AD_008";
		testDescription = "Verify on clicking the Back icon in the Add device screen the user is navigated back to the main screen";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}
	

	@Test
	public void Test() throws Exception {
		AddDevice o= new AddDevice(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("John31", "Sample123");
		Thread.sleep(3000);
		o.isAddBackIconVerified("Portal", "AddDeviceBack", "AddDeviceBack","0001", "0003", "0003", "URL", "John31", "Sample123", "Name", "Class", "009", "InputDevice"); 
		
	}
	
	
}
