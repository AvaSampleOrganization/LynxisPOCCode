package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_125 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_125";
		testDescription = "Verify whether the \"The user Details\" is not deleted and the pop up is closed while the user Click on  the \"No\" button";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_125() throws Exception {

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