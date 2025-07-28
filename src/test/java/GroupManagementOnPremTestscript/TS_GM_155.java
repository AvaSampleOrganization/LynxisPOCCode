package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_155 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_155";
		testDescription = "Verify whether the sort icon functionality is not applicable when there is no records in the grid.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_GM_155() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		waitUntilElementIsDisplayed(20, getLocators("GroupManagementOnPrem", "ExportIcon"));
		g.VerifySort_NotDisplayed("GroupManagementOnPrem", "Users", "Role_SORT_Arrow");

	}
}