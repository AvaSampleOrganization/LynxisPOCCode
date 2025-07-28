package LaneMonitors;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;

public class TS_LM_012 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_LM_012";
		testDescription = "\"Verify whether the UI will be displayed in the Operation for Lane details pop up\r\n"
				+ "\r\n"
				+ "\"";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_LM_001() throws Exception {

		LaneMonitors c = new LaneMonitors(driver, node);

		c.LoginFlow();
		c.navigateToLaneMonitor();
		c.verifyLaneStatusSortAscending();
		c.verifyLaneStatusSortDescending();
		c.LaneHypherLinkPopup();
		

	}

}