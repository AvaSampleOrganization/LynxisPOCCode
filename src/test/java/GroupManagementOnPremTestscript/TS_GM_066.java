package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_066 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_066";
		testDescription = "Verify the Save and Apply button functionality after selecting any filter.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_066() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.clickFilter();
		g.verifyRoleDropdownFunctionalities();
		g.clickSaveandapplybutton();
		g.verifyFilterSaveButton();
		g.enterFilterName();
	    g.verifyFilterCancelButton();
	
	

	}
}