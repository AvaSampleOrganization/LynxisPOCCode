package LaneMonitors;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;

public class TS_LM_001 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_LM_001";
		testDescription = "Verify whether on clicking the 'Lane Monitor' option form the 'Insights' module user navigate to the 'Lane Monitor' screen"
				+ "Verify whether the following details will be displayed to the user in the Lane Monitor when there is no record-";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_LM_001() throws Exception {

		LaneMonitors c = new LaneMonitors(driver, node);

		c.LoginFlow();
		c.navigateToLaneMonitor();
		c.completedWorkItemUI();
		c.verifyLaneMonitorsGridColumns();

	}

}