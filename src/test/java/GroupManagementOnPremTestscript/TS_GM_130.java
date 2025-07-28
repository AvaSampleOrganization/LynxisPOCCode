package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_130 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_126";
		testDescription = "Verify whether confirmation pop up is closed on Clicking on the \"close\" icon in the pop up";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_126() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.verifyNoButtonOnDeletePopup();
	}
}