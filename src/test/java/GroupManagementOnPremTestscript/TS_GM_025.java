package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_025 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_025";
		testDescription = "Verify whether multiple the users can be added in the add the users field";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_025() throws Exception {
		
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
		//g.verifyMultipleUsersCanBeAdded();
		g.verifyUserSelectionAndAddition();
		//g.verifyUserSelectionAndAddition(testdataload("GroupManagement", "TS_GM_022", "User"));		
		
		


	}
}