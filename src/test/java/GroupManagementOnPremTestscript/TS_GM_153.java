package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_153 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_153";
		testDescription = "Verify whether when the user clicks on \"next\" button it will go to next page of Record";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_153() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		g.verifyAndClickNextButton();


	}
}