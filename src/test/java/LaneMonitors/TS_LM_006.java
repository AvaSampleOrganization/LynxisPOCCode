package LaneMonitors;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;

public class TS_LM_006 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_LM_006";
		testDescription = "Verify whether on click of the filter icon, the Advanced Filter pop-up will be displayed with the mentioned UI.";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_LM_001() throws Exception {

		LaneMonitors c = new LaneMonitors(driver, node);

		c.LoginFlow();
		c.navigateToLaneMonitor();
		c.verifyFilterFunctionality();
		

	}

}