package LaneMonitors;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;

public class TS_LM_013 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_LM_013";
		testDescription = "Verify whether UI is displayed in the Connect to Lane screen:\r\n"
				+ "\r\n"
				+ ""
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
		
		c.verifyLaneConnection();
		

	}

}