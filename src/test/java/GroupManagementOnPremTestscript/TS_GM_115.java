package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_115 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_115";
		testDescription = " Verify whether the update Button in disable mode until all the mandatory field got filled ";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_115() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.verifyUpdateButtonDisabledUntilMandatoryFieldsFilled();
	}
}