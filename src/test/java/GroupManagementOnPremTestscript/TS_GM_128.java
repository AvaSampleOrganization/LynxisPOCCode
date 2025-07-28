package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_128 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_128";
		testDescription = "\"Verify whether the following format dropdown values displayed as-\r\n"
				+ "1.10\r\n"
				+ "2.20\r\n"
				+ "3.30..etc\r\n"
				+ "\"";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_128() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		g.scrollDown();
		g.verifyRecordsDropdownValues();
		
	}
}