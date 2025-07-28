package Manage_Workflow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Workflows;

public class TS_MW_075 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_075";
		testDescription = "verify on clicking the user can able to delete the workflows by clicking the delete option in the vertical meet ball";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_MW_076() throws Exception {
		Manage_Workflows a = new Manage_Workflows(driver, node);
		a.login_as_local();
		a.Navigate_ManageWorkflow();
		a.Verify_Delete_Displayed();

	}  
}
