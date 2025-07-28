package ManageWorkFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;
import pages.ManageWorkflow;

public class TS_MW_049to54 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_049to54";
		testDescription = "Verify whether the search can be applied for \"Workflow\" column in the Lane grid";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_MW_001() throws Exception {

		ManageWorkflow m = new ManageWorkflow(driver, node);

		m.LoginFlow();
		m.navigateToManageWorkflow();
		m.verifyWorkflowSearch();
		
		

	}

}