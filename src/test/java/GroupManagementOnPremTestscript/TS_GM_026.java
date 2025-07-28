package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_026 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_026";
		testDescription = "Verify whether the user can able to add a the user by adding ,multiple usernames in the add users field";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_026() throws Exception {
		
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
//		g.verifyShiftNameDropdownFunctionalities();
//		g.verifyBreakNameDropdownFunctionalities();
		
		g.verifyUserSelectionAndAddition();
//		g.verifyUserSelectionAndAddition(testdataload("GroupManagement", "TS_GM_025", "User"));
//		g.verifyUserSelectionAndAddition(testdataload("GroupManagement", "TS_GM_022", "User"));		
//		
		
		
		


	}
}