package Manage_Workflow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Workflows;

public class TS_MW_098 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_098";
		testDescription = "Verify whether on click of Save the filter will be saved and records will be displayed in the grid.";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_MW_098() throws Exception {
		Manage_Workflows a = new Manage_Workflows(driver, node);
		a.login_as_local();
		a.Navigate_ManageWorkflow();
		a.Filter_Navigation();
		a.Verify_Saved_Filter();   
	}                                                                      
}
