package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_103 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_103";
		testDescription = "Verify the user is able to update the group by selecting  in push";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_103() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		
		g.verifyUpdateGroupWithPush();

	} 
}