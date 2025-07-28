package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_045 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_045";
		testDescription = "Verify whether the \"The group added Successfully\" toaster displayed after adding the user successfully ";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_045() throws Exception {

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
		g.enterGroupName(testdataload("GroupManagement", "TS_GM_044", "GroupName"));
		g.enterDescription(testdataload("GroupManagement", "TS_GM_044", "Description"));
		g.clickPromptOption();
		g.scrollDown();
		g.VerifyAddButtonIsEnabled();
		g.clickAddButton();
		g.verifyGroupAddedToastMessage();
		

	}
}