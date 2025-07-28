package Manage_Workflow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Workflows;

public class TS_MW_091 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_091";
		testDescription = "Verify whether the entire reports are displayed in the left section when remove the entered keywords and click the search icon or enter button in keyboard .";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_MW_091() throws Exception {
		Manage_Workflows a = new Manage_Workflows(driver, node);
		a.login_as_local();
		a.Navigate_ManageWorkflow();
		a.Verify_Search_in_Site("Second_Site", "FirstSite");

	}                                 
}
