package LaneMonitors;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;

public class TS_LM_010 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_LM_010";
		testDescription = "Verify whether on  clicking the close icon, the filter pane gets closed and the applied filter gets cleared.";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_LM_001() throws Exception {

		LaneMonitors c = new LaneMonitors(driver, node);

		c.LoginFlow();
		c.navigateToLaneMonitor();
		c.filterClosefunctionality();
		

	}

}