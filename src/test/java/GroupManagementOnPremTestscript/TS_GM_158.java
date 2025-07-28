package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_158 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_158";
		testDescription = "Verify whether on clicking the sort icon from the column name, a down arrow is appeared and the column is sorted in ascending order.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_GM_158() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		waitUntilElementIsDisplayed(20, getLocators("GroupManagementOnPrem", "Users"));
		g.verifyAscendingSortFunctionality("Users");

	}
}