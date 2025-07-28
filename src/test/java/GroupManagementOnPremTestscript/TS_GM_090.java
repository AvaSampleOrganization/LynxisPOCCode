package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_090 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_090";
		testDescription = "\"Verify whether on click of the column reorder icon, the following columns and UI will be displayed with checkbox and drag and drop icon, in reorder pop-up-\r\n"
				+ "\r\n"
				+ "1. Description\r\n"
				+ "2. # Users\r\n"
				+ "3. handling Method\r\n"
				+ "4.Area\r\n"
				+ "5.Lane\r\n"
				+ "\"";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_090() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.verifyColumnReorderUI();

	}
}