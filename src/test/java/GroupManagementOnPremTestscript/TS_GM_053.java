package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_053 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_053";
		testDescription = "\"Verify whether the search can be applied for \"\"Handling Method\"\" column in the grid\r\n"
				+ "\"";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_053() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.enterExistingHandlingName();
//		g.clickSearchIcon();
//		g.verifyHandlingIsDisplayed();
		

	}
}