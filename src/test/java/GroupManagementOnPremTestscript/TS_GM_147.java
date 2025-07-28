package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_147 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_147";
		testDescription = "Verify whether there are 1,2,3 paginations displayed. Clicking on 1 will navigate to 1st page . Clicking on 2 will navigate to 2nd page and so on.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_147() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.scrollDown();
		g.verifyPaginationsAndNavigate();


	}
}