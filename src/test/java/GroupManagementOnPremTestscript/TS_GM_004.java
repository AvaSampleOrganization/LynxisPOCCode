package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_004 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_004";
		testDescription = "Verify Whether the Breadcrumbs functionality";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_004() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.clickAddNewGroup();
		g.verifyAdminbreadcrumb();
		g.verifyAddNewGroupbreadcrumbIsDisplayed();
		Thread.sleep(3000);
		g.clickOnGroupManagementBreadcrumb();
		g.verifyGroupManagementTitleIsDisplayed();

	}
}