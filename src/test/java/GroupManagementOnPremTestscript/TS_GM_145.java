package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_145 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_145";
		testDescription = "Verify whether scroll should be displayed if more than 10 records are selected.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_145() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
g.verifyGroupManagementTitleIsDisplayed();
		g.scrollDown();
		g.verifyScrollBarForMoreThan10Records();


	}
}