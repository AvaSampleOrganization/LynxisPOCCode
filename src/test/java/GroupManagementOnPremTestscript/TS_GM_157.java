package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_157 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_157";
		testDescription = "\"Verify whether the mentioned column has Alphabetical sort in the grid\r\n"
				+ "Group Name\r\n"
				+ "- Description\r\n"
				+ "- Handling Methods\r\n"
				+ "-Area\r\n"
				+ "-Lane\"";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_GM_157() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		waitUntilElementIsDisplayed(20, getLocators("GroupManagementOnPrem", "Users"));
		g.verifySortFunctionality("GroupName", "FirstGridElement_GroupName");
		g.verifySortFunctionality("HandlingMethod", "FirstGridElement_HandlingMethod");

	}
}