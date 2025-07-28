package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_038 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_038";
		testDescription = "Verify whether the number of lanes will be displayed in the right corner in the format of # selected :xx of xx";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_038() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.clickAddNewGroup();
		g.verifyAddNewGroupbreadcrumbIsDisplayed();
		g.verifyNumberOfLanesDisplayed();
		
		
		


	}
}