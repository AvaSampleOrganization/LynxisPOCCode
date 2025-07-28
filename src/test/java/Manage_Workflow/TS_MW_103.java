package Manage_Workflow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Workflows;

public class TS_MW_103 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_103";
		testDescription = "Verify whether on hovering the verical icons the following options are displayed-\r\n"
				+ "1. Edit\r\n"
				+ "2. Delete\r\n"
				+ "3. Set as Default";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_MW_103() throws Exception {
		Manage_Workflows a = new Manage_Workflows(driver, node);
		a.login_as_local();
		a.Navigate_ManageWorkflow();
		a.Filter_Navigation();
		a.Verify_Saved_Filter_UI();     
	}                                                                                      
}
