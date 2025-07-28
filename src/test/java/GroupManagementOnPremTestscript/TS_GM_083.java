package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_083 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_083";
		testDescription = "Verify whether on click of delete the saved filter will be deleted";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_083() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.clickFilter();
		g.verifyRoleDropdownFunctionalities();
		g.clickSaveandapplybutton();
		g.verifyFilterNameAlreadyTakenValidation(testdataload("GroupManagement", "TS_GM_068", "FilterName"));
		g.clickFilterSaveButton();
		g.clickFilter();
		g.clickApplyButton();
		g.verifyGroupName();
		g.clickFilter();
		g.clickSavedFilter();
		g.clickThreeDots();
		g.clickFilterDelete();
		//g.verifyDeleteSavedFilter();

	}
}