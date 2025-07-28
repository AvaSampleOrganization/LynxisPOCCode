package AddDevice;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.AddDevice;
import pages.ManageRoles;
import pages.ManageSite;
import pages.UserManagement;

public class TS_AD_042  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_AD_042";
		testDescription = "Verify the validation message when the user try to add new device with existing Device Alias Name with Data Captured Radio button selected.";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}
	

	@Test
	public void Test() throws Exception {
		AddDevice o= new AddDevice(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("John31", "Sample123");
		Thread.sleep(3000);
		o.isAddButtonDCValidationVerified("Portal", "TestDevice009", "TestDevice","0001", "0003", "0003", "URL", "John31", "Sample123", "AName", "Class", "009", "InputDevice");
		
	}
	
	
}
