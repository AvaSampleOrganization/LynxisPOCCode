package ManageWorkFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;
import pages.ManageWorkflow;

public class TS_MW_062 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_MW_062";
		testDescription = "Verify whether the mentioned UI elements is displayed in the  lane grid page, once after adding the workflow and assigning to the lane.";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_MW_001() throws Exception {

		ManageWorkflow m = new ManageWorkflow(driver, node);

		m.LoginFlow();
		m.navigateToManageWorkflow();
		m.laneGridUI();
		
		
		

	}

}