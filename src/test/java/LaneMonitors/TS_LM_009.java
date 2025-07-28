package LaneMonitors;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;

public class TS_LM_009 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_LM_009";
		testDescription = "Verify whether on click of the edit user is able to edit the filter and filter name and save it";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_LM_001() throws Exception {

		LaneMonitors c = new LaneMonitors(driver, node);

		c.LoginFlow();
		c.navigateToLaneMonitor();
		c.verifyFilterEdit();
		

	}

}