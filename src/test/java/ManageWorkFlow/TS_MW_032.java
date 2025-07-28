package ManageWorkFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;
import pages.ManageWorkflow;

public class TS_MW_032 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_032";
		testDescription = "Verify whether the workflow assigned is displayed in the workflow deployement screen ";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_MW_001() throws Exception {

		ManageWorkflow m = new ManageWorkflow(driver, node);

		m.LoginFlow();
		m.verifyWorkflowDeployment();

	}

}