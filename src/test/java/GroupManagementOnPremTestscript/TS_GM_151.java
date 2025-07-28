package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_151 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_151";
		testDescription = "Verify whether ” Next” will be enabled when the grid has more than \"10\" entity.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_151() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		g.scrollDown();
		g.verifyNextButtonEnabledForMoreThanTenEntities();


	}
}