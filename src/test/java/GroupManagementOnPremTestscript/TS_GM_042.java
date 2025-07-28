package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_042 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_042";
		testDescription = " Verify whether the user navigated back to the group management grid without saving the data by Clicking on the Cancel Button ";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_042() throws Exception {
		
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
		
		g.scrollDown();
		g.clickOnCancelButton();
		g.verifyGroupManagementTitleIsDisplayed();
		
		
		


	}
}