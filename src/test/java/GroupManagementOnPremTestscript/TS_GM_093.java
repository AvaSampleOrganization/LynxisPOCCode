package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_093 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_093";
		testDescription = "Verify whether once the pop-up is closed the results are refelcted in the grid.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_093() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		//g.verifyResultsReflectedInGrid();
		g.verifyClosePopupByClickingOutside();
		g.verifyGroupName();

	}
}