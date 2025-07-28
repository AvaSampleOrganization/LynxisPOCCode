package ManageWorkFlows;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.ManageRoles;
import pages.ManageSite;
import pages.ManageWorkFlows;
import pages.UserManagement;

public class TS_MW_001  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_MW_001, TS_MW_002, TS_MW_023";
		testDescription = " Verify whether the mentioned UI is displayed in \"Manage Workflow\",  page.\r\n"
				+ "	 * The mentioned UI will be displayed-\r\n"
				+ "		1. Header  (Admin module will be highlighted and other modules will be clickable)\r\n"
				+ "		2. Breadcrumbs\r\n"
				+ "		3. Title: Manage Work Flows\r\n"
				+ "		4. Import Work Flow - Button\r\n"
				+ "		5. + New Workflow - Button\r\n"
				+ "		Two Sections\r\n"
				+ "		6. Site\r\n"
				+ "		When no records found the mentioned UI will be displayed-\r\n"
				+ "		*Verbiage- \"No Areas Found\" in bold \r\n"
				+ "		*Based on the data selected under site, data will be displayed in right section. When no data found- \"No Workflows Found\", bold along with the text as- \"Add workflows to view here\".\r\n"
				+ "	 * ";
		category = "Smoke_test";
		testAuthor = "Lathika";
	}
	

	@Test
	public void Test() throws Exception {
		ManageWorkFlows o= new ManageWorkFlows(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Automation", "Sample@123");
		Thread.sleep(3000);
		o.isManageWorkFlowsUIVerification("Invalid");
		
	}

}