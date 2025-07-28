package LaneMonitors;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;

public class TS_LM_014 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_LM_014";
		testDescription = "Verify whether on clicking the done button the lane will be connected and user will be navigate to the Lane Monitor grid";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_LM_001() throws Exception {

		LaneMonitors c = new LaneMonitors(driver, node);

		c.LoginFlow();
		c.navigateToLaneMonitor();
		
		c.verifyLaneConnection2();
		

	}

}