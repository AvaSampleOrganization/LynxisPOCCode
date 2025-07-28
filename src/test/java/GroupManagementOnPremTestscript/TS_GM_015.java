package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_015 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_015";
		testDescription = "Verify whether the user is at the start of the bar the left arrow will be disabled.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_015() throws Exception {
		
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
		g.verifyShiftNameDropdownFunctionalities();
		g.verifyBreakNameDropdownFunctionalities();
		g.verifyLeftArrowIsDisabledAtStart();
		
		
		
		


	}
}