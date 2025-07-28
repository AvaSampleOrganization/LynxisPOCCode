package ManageWorkFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;
import pages.ManageWorkflow;

public class TS_MW_063 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_063";
		testDescription = "Verify whether when no workflows are found under a specific lane the following message will be displayed- \"No Workflows Found\"";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_MW_001() throws Exception {

		ManageWorkflow m = new ManageWorkflow(driver, node);

		m.LoginFlow();
		m.navigateToManageWorkflow();
		m.verifyNoWorkflowsMessage();
		
		
		

	}

}