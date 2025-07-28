package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_098 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_098";
		testDescription = "Verify Whether the user cannot enter the existing group name ";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_098() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		//g.clickEditIcon();
		g.existingGroupName1();

	}
}