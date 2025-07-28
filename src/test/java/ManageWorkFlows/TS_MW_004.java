package ManageWorkFlows;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.ManageRoles;
import pages.ManageSite;
import pages.ManageWorkFlows;
import pages.UserManagement;

public class TS_MW_004  extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_MW_004";
		testDescription = "*Title: Lane\r\n"
				+ "*View icon: Lane Grid and Workflow (By default Lane grid view will be selected)\r\n"
				+ "*#Lanes: N (The count of number of lanes under the particular site will be displayed, 'N' denotes the number)\r\n"
				+ "*#Workflows: N (The count of number of work items under the particular lanes will be displayed & the workflow names will not be duplicated, 'N' denotes the number)\r\n"
				+ "*Under which Lanes will be displayed in accordion structure. Under each lane the workflow grid will be displayed with the mentioned columns-\r\n"
				+ "1. Workflow\r\n"
				+ "2. Version\r\n"
				+ "3. Created By\r\n"
				+ "4. Modified By\r\n"
				+ "5. Label\r\n"
				+ "6. Actions\r\n"
				+ "7.No Lanes found message ";
		category = "Smoke_test";
		testAuthor = "Lathika";
		
	}
	
	@Test
	public void Test() throws Exception {
		ManageWorkFlows o= new ManageWorkFlows(driver, node);
		o.launch_Wobrowser();
		o.VerifyUserLogin("Adam21", "Sample123");
		Thread.sleep(3000);
		o.isWorkFlowUIVerification();
	}

}
