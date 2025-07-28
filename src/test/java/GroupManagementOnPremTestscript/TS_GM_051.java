package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_051 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_051";
		testDescription = "\"Verify whether the search can be applied for \"\"group\"\" column in the grid\r\n"
				+ "\"";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_051() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.enterExistingGroupName();		

	}
}