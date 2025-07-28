package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_064 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_064";
		testDescription = "Verify whether on click of the filter icon, the Advanced Filter pop-up will be displayed with the mentioned UI.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_064() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.verifyAdvancedFilterPopupUI();
		
		

	}
}