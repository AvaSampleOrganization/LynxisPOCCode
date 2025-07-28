package Manage_Workflow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Workflows;

public class TS_MW_094 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_094";
		testDescription = "Verify the Save and Apply button functionality after selecting Modified By filter.";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_MW_094() throws Exception {
		Manage_Workflows a = new Manage_Workflows(driver, node);
		a.login_as_local();
		a.Navigate_ManageWorkflow();
		a.Filter_Navigation();
		a.Verify_CreatedBy_Filter_Function("Second_Modified_By_Date", "First_Modified_By_Date");
  
	}                                       
}
