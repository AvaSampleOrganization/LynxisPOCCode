package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_156 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_156";
		testDescription = "Verify whether the sort icon is applicable when there is more than one records in the grid.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_GM_156() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		waitUntilElementIsDisplayed(20, getLocators("GroupManagementOnPrem", "Users"));
		g.VerifySort_MoreRecords("GroupManagementOnPrem", "Users");

	}
}