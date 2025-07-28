package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_034 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_034to38";
		testDescription = "Verify whether the checkbox near the area is displayed as '-' when the lane IDs are partially selected";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_034to38() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		Thread.sleep(7000);
		g.verifyGroupManagementTitleIsDisplayed();
		g.clickAddNewGroup();
		g.verifyAddNewGroupbreadcrumbIsDisplayed();
		// g.verifyCheckboxDisplayedAsDashWhenPartiallySelected();

		g.verifyCheckboxDisplayedAsDashWhenPartiallySelected1();

	}
}