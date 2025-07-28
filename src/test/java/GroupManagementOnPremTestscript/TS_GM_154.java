package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_154 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_154";
		testDescription = "Verify the user is able to export the records from the \"Group Management\" grid page.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_GM_154() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		waitUntilElementIsDisplayed(20, getLocators("GroupManagementOnPrem", "ExportIcon"));
		g.verify_GroupManagement_ExcelExport();

	} 
}