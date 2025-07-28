package Manage_Workflow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Manage_Workflows;

public class TS_MW_096 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_096";
		testDescription = "Verify whether the user is able to perform the mentioned functionalities in \"Filter Name\" field.";
		category = "Test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_MW_096() throws Exception {
		Manage_Workflows a = new Manage_Workflows(driver, node);
		a.login_as_local();
		a.Navigate_ManageWorkflow();
		a.Filter_Navigation();
		a.Verify_Filter_Combination();
  
	}                                                    
}
