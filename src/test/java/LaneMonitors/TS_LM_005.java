package LaneMonitors;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;

public class TS_LM_005 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_LM_005";
		testDescription = "Verify whethe the  following details will be displayed in the reorder popup with the check box checked:\r\n"
				+ "*Lane Status\r\n"
				+ "*Gate Arm \r\n"
				+ "*Lane Indicators \r\n"
				+ "* Loops\r\n"
				+ "*OOS\r\n"
				+ "2. Restore defaults- Button";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_LM_001() throws Exception {

		LaneMonitors c = new LaneMonitors(driver, node);

		c.LoginFlow();
		c.navigateToLaneMonitor();
		c.verifyReorderValues();
		
		c.verifyColumnHidingOnCheckboxUncheck();
		c.verifyPopupClosureOnOutsideClick();
		

	}

}