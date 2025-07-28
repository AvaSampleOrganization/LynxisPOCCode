package LaneMonitors;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;

public class TS_LM_004 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_LM_004";
		testDescription = "Verify whether the entire reports are displayed in the grid when remove the entered keywords and click the search icon or enter button in keyboard .";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_LM_001() throws Exception {

		LaneMonitors c = new LaneMonitors(driver, node);

		c.LoginFlow();
		c.navigateToLaneMonitor();
		c.lanelikeSearchFunctionality();
		c.verifyNoRecords();

	}

}