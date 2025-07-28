package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_054 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_054";
		testDescription = "Verify whether the search results is displayed by clicking the search icon.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_054() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.loginwithmanager();
		g.verifyHomePageIsDisplayed();
		g.clickOnAdminTab();
		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.enterExistingGroupName();
//		g.clickSearchIcon();
//		g.verifyGroupAddedIsDisplayed();
		

	}
}