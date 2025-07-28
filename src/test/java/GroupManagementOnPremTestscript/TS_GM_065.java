package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_065 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_065";
		testDescription = "\"Verify whether the mentioned functionalities in \"\"Role\"\" dropdown field\r\n"
				+ "\"";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_065() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.clickFilter();
		g.verifyRoleDropdownFunctionalities();
		
	
	}
}