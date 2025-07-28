package Manage_Workflow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Workflows;

public class TS_MW_100 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_100";
		testDescription = "Verify whether on click of \"Set as Default\" the filter will be marked as \"Default\" tag and the tag should be removed for the previously marked filter. ";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_MW_100() throws Exception {
		Manage_Workflows a = new Manage_Workflows(driver, node);
		a.login_as_local();
		a.Navigate_ManageWorkflow();
		a.Filter_Navigation();
		a.Verify_Saved_Filter_SetDefault();     
	}                                                                          
}
