package Manage_Workflow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Workflows;

public class TS_MW_082 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_082";
		testDescription = "Verify whether the user can sort the \"Manage workflow-Lane gird\" and records through sort options and functionalities, when more than one record is added.\r\n"
				+ "";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_MW_082() throws Exception {
		Manage_Workflows a = new Manage_Workflows(driver, node);
		a.login_as_local();
		a.Navigate_ManageWorkflow();
		a.verifySortFunctionality("Modified_By_Grid_Title", "First_Modified_By_Name");

	}                
}
