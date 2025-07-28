package Manage_Workflow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Workflows;

public class TS_MW_077 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_077";
		testDescription = "Verify whether on clicking the No button in the delete toaster, the worklow is not deleted and the toaster is closed";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_MW_077() throws Exception {
		Manage_Workflows a = new Manage_Workflows(driver, node);
		a.login_as_local();
		a.Navigate_ManageWorkflow();
		a.Verify_No_DeleteConfirmation();

	}  
}
