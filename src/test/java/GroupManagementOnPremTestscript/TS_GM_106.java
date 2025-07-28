package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_106 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_106";
		testDescription = "Verify whether Shift and break hours timing will be displayed in bar format. (Dark blue- Shift time and Orange- Break time, Red line- Indicates the current time)";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_106() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		g.clickAddNewGroup();
		g.verifyAddNewGroupHeaderIsDisplayed();
		g.verifyShiftBreakbarFormatIsDisplayed();
	 
	}
}