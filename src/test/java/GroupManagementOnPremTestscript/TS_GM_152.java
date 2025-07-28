package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_152 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_152";
		testDescription = "Verify whether “Next” will be disabled when the user is in last page of the grid.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_152() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
//		g.verifyGroupManagementTitleIsDisplayed();
		g.scrollDown();
		Thread.sleep(6000);
		g.clickNextUntilDisabled();


	}
}