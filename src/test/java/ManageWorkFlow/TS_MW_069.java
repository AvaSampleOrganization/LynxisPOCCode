package ManageWorkFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;
import pages.ManageWorkflow;

public class TS_MW_069 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_069";
		testDescription = "Verify whether on clicking the workflow, the user is navigated to the workflow screen.";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_MW_001() throws Exception {

		ManageWorkflow m = new ManageWorkflow(driver, node);

		m.LoginFlow();
		m.navigateToManageWorkflow();
		m.verifyWorkflowNavigation();
		
		
		

	}

}