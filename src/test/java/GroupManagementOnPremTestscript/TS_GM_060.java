package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_060 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_060";
		testDescription = "Verify whether the entire reports are displayed in the grid when remove the entered keywords and click the search icon or enter button in keyboard .";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_060() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		g.verifyKeywordClearedOnRemoveIconClick();
		g.enter();
		g.verifyGroupAddedIsDisplayed();
		
	} 
}