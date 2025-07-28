package LaneMonitors;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;

public class TS_LM_007 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_LM_007";
		testDescription = "Verify whether on providing same filter name again by the user validation will be displayed as-\"Filter name already taken\".";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_LM_001() throws Exception {

		LaneMonitors c = new LaneMonitors(driver, node);

		c.LoginFlow();
		c.navigateToLaneMonitor();
		c.verifyFilternamealreadytaken();
		

	}

}