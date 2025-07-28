package Manage_Workflow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Workflows;

public class TS_MW_087 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_087";
		testDescription = "Verify whether the search results is displayed by clicking the enter key .";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_MW_087() throws Exception {
		Manage_Workflows a = new Manage_Workflows(driver, node);
		a.login_as_local();
		a.Navigate_ManageWorkflow();
		a.Verify_Search_In_Grid("Second_WorkFlow", "First_WorkFlow");

	}                         
}
