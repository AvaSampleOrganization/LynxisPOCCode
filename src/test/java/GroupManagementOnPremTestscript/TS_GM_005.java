package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_005 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_005";
		testDescription = "Verify Whether the user is able to navigate back to the group management screen";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_005() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.clickAddNewGroup();
		g.verifyAdminbreadcrumb();
		g.verifyAddNewGroupBackIconIsDisplayed();
		g.clickOnAddNewGroupBackIcon();
		g.verifyGroupManagementTitleIsDisplayed();
		


	}
}