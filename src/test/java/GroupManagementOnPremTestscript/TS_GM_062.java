package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_062 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_062";
		testDescription = "\"Verify whether the user can sort the \"\"The group management\"\" and records through sort options and functionalities, when more than one record is added.\r\n"
				+ "\"";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_062() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		g.verifyGroupColumnSorting();
	} 
}