package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_087 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_087";
		testDescription = "Verify whether on checking the \"Show deleted items\" in filter. the deleted items will be restored in the grid and only deleted records will be displayed in mentioned UI-\r\n"
				+ "1. All the delete records are highlighted in red color with \"Restore\" icon.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_086() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.loginwithmanager();
		g.verifyHomePageIsDisplayed();
		g.clickOnAdminTab();
		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.verifyShowDeletedItemsFilter();

	}
}