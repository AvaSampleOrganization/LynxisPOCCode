package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_014 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_014";
		testDescription = "Verify whether the Left and right arrows will be displayed to the user to view the entire hours details.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_014() throws Exception {
		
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
		g.verifyShiftAndBreakTimeIsDisplayed();
		g.verifyShiftBreakLeftArrowIsDisplayed();
		g.verifyShiftBreakRightArrowIsDisplayed();
		
		
		
		


	}
}