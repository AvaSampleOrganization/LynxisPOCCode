package ManageWorkFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;
import pages.ManageWorkflow;

public class TS_MW_039 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_039to46";
		testDescription = "Verify the mentioned UI elements should be displayed on clicking the Assign Workflow pop up ";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_MW_001() throws Exception {

		ManageWorkflow m = new ManageWorkflow(driver, node);

		m.LoginFlow();
		m.navigateToManageWorkflow();

		m.verifyAssignWorkflowPopup();
		m.verifyCancelButtonFunctionality();
		m.verifyActionColumnOptions();
		m.verifyEditWorkflowNavigation();
		m.verifyEditToasterDisplay();
		m.verifyWorkflowDeletionToaster();
		

	}

}