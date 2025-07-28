package Manage_Workflow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Workflows;

public class TS_MW_084 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_084";
		testDescription = "Verify whether the search can be applied for Modified by column in the Lane grid.";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_MW_084() throws Exception {
		Manage_Workflows a = new Manage_Workflows(driver, node);
		a.login_as_local();
		a.Navigate_ManageWorkflow();
		a.Verify_Search_In_Grid("Second_Modified_By_Name", "First_Modified_By_Name");

	}                    
}
