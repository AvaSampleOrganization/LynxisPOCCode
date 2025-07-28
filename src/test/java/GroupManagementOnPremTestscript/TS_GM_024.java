package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_024 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_024";
		testDescription = "Verify whether the no the users found message gets displayed if no the users found in the add new the users field";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_024() throws Exception {
		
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
		g.verifyNoUsersFoundMessage(testdataload("GroupManagement", "TS_GM_024", "User"));
		
		
		


	}
}