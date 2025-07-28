package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_031 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_031";
		testDescription = "Verify whether the removed lanes from the manage sites screen will get removed in the entitlements field in the add new groups screen";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_031() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.loginwithmanager();
		g.verifyHomePageIsDisplayed();
		g.clickOnAdminTab();
		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.clickAddNewGroup();
		g.verifyAddNewGroupbreadcrumbIsDisplayed();
		//g.verifyRemovedLanesInManageSitesReflectedInEntitlements();
		
		
		


	}
}