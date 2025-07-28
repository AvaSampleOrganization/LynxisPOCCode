package ManageWorkFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;
import pages.ManageWorkflow;

public class TS_MW_001 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_001";
		testDescription = "Verify the mentioned UI elements should be displayed on clicking the Assign Workflow pop up ";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_MW_001() throws Exception {

		ManageWorkflow m = new ManageWorkflow(driver, node);

		m.LoginFlow();
		Thread.sleep(2000);
		m.navigateToManageWorkflow();
		Thread.sleep(2000);
		m.verifyAssignWorkflowPopup();
		m.verifyCancelButtonFunctionality();
		m.verifyCloseIconFunctionality();
		m.verifyMultipleWorkflowAssignment();
		m.verifyWorkflowDeletion();

	}

}