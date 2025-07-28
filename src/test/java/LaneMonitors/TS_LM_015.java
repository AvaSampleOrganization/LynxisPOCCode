package LaneMonitors;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;

public class TS_LM_015 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_LM_015";
		testDescription = "Verify whether the connection is disconnected and the following details is displayed when the user clicks on the disconnect button.\r\n"
				+ " - Connect Button\r\n"
				+ " - Connection state: uninitialized";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_LM_001() throws Exception {

		LaneMonitors c = new LaneMonitors(driver, node);

		c.LoginFlow();
		c.navigateToLaneMonitor();
		
		c.verifyLaneConnection1();
		

	}

}