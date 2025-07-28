package AddDevice;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.AddDevice;
import pages.ManageRoles;
import pages.ManageSite;
import pages.UserManagement;

public class TS_AD_017  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_AD_017";
		testDescription = "Verify Delete pop-up is displayed on clicking the Delete Button in the Device View screen.";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}
	

	@Test
	public void Test() throws Exception {
		AddDevice o= new AddDevice(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("John31", "Sample123");
		Thread.sleep(3000);
		o.isDeleteButtonNavigation(); 
		
	}
	
	
}
