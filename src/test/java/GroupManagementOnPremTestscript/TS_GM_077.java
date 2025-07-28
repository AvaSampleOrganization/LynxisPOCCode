package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_077 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_077";
		testDescription = "Verify whether if the related results are not available \"No records found\" message will be displayed in the grid on clicking Apply button.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_077() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.verifyNoRecordsFoundMessageDisplayed();

	}
}