package ManageWorkFlows;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.ManageRoles;
import pages.ManageSite;
import pages.ManageWorkFlows;
import pages.UserManagement;

public class TS_MW_006  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_MW_006, TS_MW_007, TS_MW_008, TS_MW_009, TS_MW_010, TS_MW_011, TS_MW_012, TS_MW_013, TS_MW_014, TS_MW_015";
		testDescription = "Verify whether the mentioned UI elements are displayed in the pop up. \r\n"
				+ "		 *The following UI elements will be displayed as pop up \r\n"
				+ "			1. Title: Import\r\n"
				+ "			2. Areas - Select as place holder \r\n"
				+ "			3. Upload - Drag and Drop file here or choose file as placeholder\r\n"
				+ "			4. Cancel- Button\r\n"
				+ "			5. Import- Button in disable mode\r\n"
				+ "			6. Close icon";
		category = "Smoke_test";
		testAuthor = "Lathika";
		
	}
	
	@Test
	public void Test() throws Exception {
		ManageWorkFlows o= new ManageWorkFlows(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample123");
		Thread.sleep(3000);
		o.isImportVerification();
	}

}
