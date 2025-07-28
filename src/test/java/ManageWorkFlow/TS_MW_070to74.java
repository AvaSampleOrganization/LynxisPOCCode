package ManageWorkFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;
import pages.ManageWorkflow;

public class TS_MW_070to74 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_070to74";
		testDescription = "Verify the mentioned options is displayed when clicking on the vertical meetball icon in the action column of the lane grid";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_MW_001() throws Exception {

		ManageWorkflow m = new ManageWorkflow(driver, node);

		m.LoginFlow();
		m.navigateToManageWorkflow();
		m.verifyLaneGridActionOptions();
		m.verifyWorkflowEditNavigation();
		m.verifyEditToasterDetails();
		m.verifyWorkflowVersionUpdate();
		m.verifyWorkflowUpdateCancellation();
		
		
		

	}

}