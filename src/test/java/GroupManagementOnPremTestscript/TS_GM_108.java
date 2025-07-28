package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_108 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_108";
		testDescription = "Verify whether the user is at the start of the bar the left arrow will be disabled.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_108() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		g.clickAddNewGroup();
		g.verifyAddNewGroupHeaderIsDisplayed();
		g.verifyLeftArrowIsDisabledAtStart();
	}
} 