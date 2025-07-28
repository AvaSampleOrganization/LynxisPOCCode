package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_081 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_081";
		testDescription = "\"Verify whether on hovering the vertical icons the following options are displayed-\r\n"
				+ "1. Edit\r\n"
				+ "2. Delete\r\n"
				+ "3. Set as Default\"";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_081() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
//		g.verifyGroupManagementTitleIsDisplayed();
		g.clickFilter();
		g.verifyRoleDropdownFunctionalities();
		g.clickSaveandapplybutton();
		g.verifyFilterNameAlreadyTakenValidation(testdataload("GroupManagement", "TS_GM_068", "FilterName"));
		g.clickFilterSaveButton();
		g.clickFilter();
		g.clickSaveandapplybutton();
//		g.clickFilterSaveButton();
//		g.verifyAlreadyAddedFilterToastMessage();
		g.clickFilter();
		g.clickSavedFilter();
		g.clickThreeDots();
		g.verifyVerticalIconOptions();
		g.clickFilterDelete();

	}
}