package LaneMonitors;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;

public class TS_LM_016 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_LM_016";
		testDescription = "Verify whether the Lane Status Status displays based on the current nodes status in the running workflow ."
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
		
		c.verifyLaneGrid();
		

	}

}