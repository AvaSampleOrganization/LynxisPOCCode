package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_028 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_028";
		testDescription = "Verify whether the added lanes accross the areas in manage sites screen will get reflected in the entitlements field";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_028() throws Exception {
		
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
		//g.verifyAddedAreasInManageSitesReflectedInEntitlements();
		
		g.verifyAddedAreasInManageSitesReflectedInEntitlements();
		
		


	}
}