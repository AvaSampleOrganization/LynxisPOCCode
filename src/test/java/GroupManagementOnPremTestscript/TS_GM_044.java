package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_044 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_044";
		testDescription = " Verify whether the Add Button is clickable after all the mandatory fields got filled ";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_044() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		Thread.sleep(5000);
		g.verifyGroupManagementTitleIsDisplayed();
		Thread.sleep(5000);
		g.clickAddNewGroup();
		g.verifyAddNewGroupbreadcrumbIsDisplayed();
		g.enterGroupName(testdataload("GroupManagement", "TS_GM_044", "GroupName"));
		g.enterDescription(testdataload("GroupManagement", "TS_GM_044", "Description"));
		g.clickPromptOption();
		g.scrollDown();
		//g.verifyUserSelectionAndAddition(testdataload("GroupManagement", "TS_GM_022", "User"));
		//g.verifyCheckboxCheckedWhenLaneIDsFullySelected();
		Thread.sleep(8000);
		g.VerifyAddButtonIsEnabled();

	} 
}