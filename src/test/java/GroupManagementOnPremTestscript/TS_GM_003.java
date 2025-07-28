package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_003 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_003";
		testDescription = "Verify whether the following details displayed to the user initially  in the Add New group  screen.\r\n"
				+ "1.Add New the group header with back icon.\r\n" + "    - the group name.\r\n"
				+ "    - Description\r\n" + "    - Handling Method\r\n" + "    -Push and Prompt Radio buttons \r\n"
				+ "2.The users Header\r\n" + "    - Add the users \r\n" + "    - Add Multiple the users Button.\r\n"
				+ "3. Entitlement Header:\r\n" + "    - Functional Area\r\n" + "    - Lane\r\n" + "    - Workitems\r\n"
				+ "4.Cancel button\r\n" + "5.Add Button";
		category = "UI";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_003() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
		g.verifyGroupManagementTitleIsDisplayed();
		g.clickAddNewGroup();
		g.verifyAllAddNewGroupElements();

	}
}