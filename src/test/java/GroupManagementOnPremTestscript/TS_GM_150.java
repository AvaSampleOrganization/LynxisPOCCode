package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_150 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_150";
		testDescription = "Verify whether when the user clicks on \"Prev\" button it will go back to the previous page of the Record.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_150() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		g.scrollDown();
		g.verifyPrevButtonNavigatesToPreviousPage();


	}
}