package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_059 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_059";
		testDescription = "Verify whether all the records are displayed on clearing the keywords and click on the Search icon/ Enter button.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_059() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
//		g.verifyGroupManagementTitleIsDisplayed();
		g.verifyKeywordClearedOnRemoveIconClick();
		g.enter();
		g.verifyGroupAddedIsDisplayed();
		
		

	}
}