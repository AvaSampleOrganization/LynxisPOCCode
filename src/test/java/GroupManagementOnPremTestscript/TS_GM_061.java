
package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_061 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_061";
		testDescription = "Verify whether the no record found message displayed if there is no record found";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_061() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
//		g.loginwithmanager();
//		g.verifyHomePageIsDisplayed();
//		g.clickOnAdminTab();
//		g.clickOnGroupManagement();
//		g.verifyGroupManagementTitleIsDisplayed();
		g.verifyRemoveIconDisplayedInSearchBox();
		
		g.verifyNoRecordFoundMessage();
		
		

	}
}