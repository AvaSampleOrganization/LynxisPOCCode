package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_127 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_127";
		testDescription = "Verify whether the no of records displayed as dropdown if there are more than 10 records";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_127() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.scrollDown();
		g.verifyDropdownForMoreThan10Records();
	}
}