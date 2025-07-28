package Manage_Workflow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Workflows;

public class TS_MW_097 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_097";
		testDescription = "Verify whether on providing same filter name again by the user validation will be displayed as-\"Filter name already taken\".";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_MW_097() throws Exception {
		Manage_Workflows a = new Manage_Workflows(driver, node);
		a.login_as_local();
		a.Navigate_ManageWorkflow();
		a.Filter_Navigation();
		a.Verify_Saved_Filter_Validation();   
  
	}                                                        
}
