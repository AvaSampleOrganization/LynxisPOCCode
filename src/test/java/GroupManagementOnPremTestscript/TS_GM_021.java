package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_021 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_021";
		testDescription = "Verify whether on typing a the username, the relevant results will be displayed in a dropdown in the add the users field";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_021() throws Exception {
		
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
		g.verifyUsernameDropdownResults(testdataload("GroupManagement", "TS_GM_021", "User"));
		
		
		
		


	}
}