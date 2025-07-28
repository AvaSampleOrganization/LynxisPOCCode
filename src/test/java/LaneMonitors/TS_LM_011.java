package LaneMonitors;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;

public class TS_LM_011 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_LM_011";
		testDescription = "Verify whether the user can sort the \"Lane Monitor\" and records through sort options and functionalities, when more than one record is appeared in the grid";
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
		

	}

}