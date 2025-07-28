package Manage_Workflow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Workflows;

public class TS_MW_095 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_095";
		testDescription = "Verify the Save and Apply button functionality after selecting Created By filter.";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_MW_095() throws Exception {
		Manage_Workflows a = new Manage_Workflows(driver, node);
		a.login_as_local();
		a.Navigate_ManageWorkflow();
		a.Filter_Navigation();
		a.Verify_CreatedBy_Filter_Function("Second_Created_By_Date", "First_Created_By_Date");
  
	}                                         
}
