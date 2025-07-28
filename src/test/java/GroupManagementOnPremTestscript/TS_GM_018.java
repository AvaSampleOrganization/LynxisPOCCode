package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_018 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_018";
		testDescription = "Verify whether the user is able to add the user  by selecting the handling method check box\r\n"
				+ ""
				+ ""
				+ "\"";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_018() throws Exception {
		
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
		g.defaultPushOption();
		g.verifyShiftNameDropdownFunctionalities();
		g.verifyBreakNameDropdownFunctionalities();
	//	g.verifyUserSelectionAndAddition(testdataload("GroupManagement", "TS_GM_018", "User"));
		
		
		
		
		


	}
}