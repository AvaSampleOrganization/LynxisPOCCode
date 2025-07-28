package Manage_Workflow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Workflows;

public class TS_MW_085 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_085";
		testDescription = "Verify whether the search can be applied for \"Label\" column in the Lane grid";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_MW_085() throws Exception {
		Manage_Workflows a = new Manage_Workflows(driver, node);
		a.login_as_local();
		a.Navigate_ManageWorkflow();
		a.Verify_Search_In_Grid("Second_Lane", "First_Lane");

	}                       
}
