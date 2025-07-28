package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_085 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_085";
		testDescription = "Verify whether the default filter will be applied in the grid always.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_085() throws Exception {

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
		g.verifySetAsDefaultFunctionality();
		
		g.clickThreeDots();
		g.clickFilterDelete();
		
		//g.verifyDefaultFilterAppliedInGrid();

	}
}