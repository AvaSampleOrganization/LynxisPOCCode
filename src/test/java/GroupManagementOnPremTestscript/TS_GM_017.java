package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_017 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_017";
		testDescription = "Verify whether shift name will be displayed at the top selected by the user. At bottom the total hours will be indicated as 00:00 to 00:00. This will change on moving bar.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_017() throws Exception {
		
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
	//	g.moveBar();
		g.verifyShiftNameAndTotalHours();
		
		
		
		


	}
}