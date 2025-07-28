package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_022 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_022";
		testDescription = "Verify whether the user will be selected and added in the bottom of the field with the relevant profile picture on clicking the username in the results";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_022() throws Exception {
		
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
		//g.verifyUserSelectionAndAddition(testdataload("GroupManagement", "TS_GM_022", "User"));
		
		
		


	}
}