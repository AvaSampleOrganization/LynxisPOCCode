package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_068 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_068";
		testDescription = "Verify whether on providing same filter name again by the user validation will be displayed as-\"Filter name already taken\".";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_068() throws Exception {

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
		g.clickSaveandapplybutton();
		g.clickFilterSaveButton();
		g.verifyAlreadyAddedFilterToastMessage();
		g.clickFilter();
		g.clickSavedFilter();
		g.clickThreeDots();
		g.clickFilterDelete();
		
		
		
		
		
		
		

	}
}