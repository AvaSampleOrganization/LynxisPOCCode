package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_011 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_011";
		testDescription = "\"Verify whether the user can able to perform the functionalities in Shift Name dropdown,\r\n"
				+ "\"";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_011() throws Exception {
		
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
		g.verifyShiftNameIsDisplayed();
		g.verifyShiftNameDropdownFunctionalities();
		//g.shiftDropdownScroll();
		
		
		
		


	}
}