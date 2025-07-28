package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_036 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_036";
		testDescription = "Verify Whether on unchecking the area, all the lane IDs inside the lane will be unchecked";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_036() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		g.clickAddNewGroup();
		g.verifyAddNewGroupbreadcrumbIsDisplayed();

		g.verifyUncheckingAreaUnchecksAllLaneIDs();

	}
}  