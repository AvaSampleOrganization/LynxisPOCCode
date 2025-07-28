package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_033 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_033";
		testDescription = "Verify whether the checkbox near the area is remained uncheck if the user does not select any of the lane ID";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_033() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		g.clickAddNewGroup();
		g.verifyAddNewGroupbreadcrumbIsDisplayed();
		g.verifyCheckboxRemainsUncheckedWithoutLaneSelection();

 
	}
}