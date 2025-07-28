package Manage_Workflow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Workflows;

public class TS_MW_076 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_076";
		testDescription = "Verify whether on clicking the yes button in the delete pop up, the workflow is deleted and toastmessage is displayed as  \"The workflow has been successfully deleted and can be restored later in the filter.\"";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_MW_076() throws Exception {
		Manage_Workflows a = new Manage_Workflows(driver, node);
		a.login_as_local();
		a.Navigate_ManageWorkflow();
		a.Verify_DeleteFunction();

	}
}
