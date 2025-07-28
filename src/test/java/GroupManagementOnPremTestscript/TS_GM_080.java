package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_080 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_080";
		testDescription = "Verify whether initially the first saved filter will be marked as \"Default\" tag and against each filter vertical icons are displayed.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_080() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.clickFilter();
		g.verifyRoleDropdownFunctionalities();
		g.clickSaveandapplybutton();
		g.verifyFilterNameAlreadyTakenValidation(testdataload("GroupManagement", "TS_GM_068", "FilterName"));
		g.clickFilterSaveButton();
		g.clickFilter();
		g.clickSaveandapplybutton();
		g.clickFilter();
		g.clickSavedFilter();
		g.clickThreeDots();
		g.clickFilterDelete();
		
 
	}
}