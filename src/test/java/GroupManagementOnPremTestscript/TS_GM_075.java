package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_075 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_075";
		testDescription = "Verify whether on clicking the clear button the Save & Apply and the Apply button will be in disabled state.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_075() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.verifyClearButtonDisablesSaveAndApplyButtons();

	}
}