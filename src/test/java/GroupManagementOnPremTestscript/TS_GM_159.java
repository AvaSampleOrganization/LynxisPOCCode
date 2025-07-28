package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_159 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_159";
		testDescription = "Verify whether when the user clicks on the Sort icon again, the up arrow icon is displayed and the column is sorted in descending order.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_GM_159() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		waitUntilElementIsDisplayed(20, getLocators("GroupManagementOnPrem", "Users"));
		g.verifyDescendingSortFunctionality("Users", "Users_SORT_Arrow");

	}
}