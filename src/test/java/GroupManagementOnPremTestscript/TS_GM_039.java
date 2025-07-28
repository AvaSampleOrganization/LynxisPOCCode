package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_039 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_039";
		testDescription = "Verify whether the number of lanes will be displayed as # selected :10 of 10 if all the 10 records are selected";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_039() throws Exception {
		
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
		
		
		g.verifyNumberOfLanesDisplayed2();
		
		
		


	}
}