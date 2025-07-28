package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_120 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_120";
		testDescription = "Verify whether on click of delete icon for a the user not associated with any the user, the user is deleted and toaster will be displayed with respective verbiage- \"The user has been successfully deleted and can be restored later in the filter.\" for 3 seconds. ";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_120() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.loginwithmanager();
		g.verifyHomePageIsDisplayed();
		g.clickOnAdminTab();
		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.verifyDeleteFunctionalityAndToasterMessage();
	}
}