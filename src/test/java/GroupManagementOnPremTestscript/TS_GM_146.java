package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_146 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_146";
		testDescription = "Verify whether initially pagination will be in hidden mode, When there is more than \"10\", \"Records\" in the grid the pagination will be displayed";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_146() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.scrollDown();
		g.verifyPaginationVisibility();


	}
}