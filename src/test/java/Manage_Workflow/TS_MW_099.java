package Manage_Workflow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Workflows;

public class TS_MW_099 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_099";
		testDescription = "Verify whether on click of the edit user is able to edit the filter and filter name and save it";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_MW_099() throws Exception {
		Manage_Workflows a = new Manage_Workflows(driver, node);
		a.login_as_local();
		a.Navigate_ManageWorkflow();
		a.Filter_Navigation();
		a.Verify_Saved_Filter_Edit();   
	}                                                                          
}
