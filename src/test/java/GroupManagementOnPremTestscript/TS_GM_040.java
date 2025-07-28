package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_040 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_040";
		testDescription = "Verify whether on opening the second area accordion, the first accordion will automatically gets closed";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_040() throws Exception {
		
		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate(); 
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		g.clickAddNewGroup();
		g.verifyAddNewGroupbreadcrumbIsDisplayed();
		g.verifyFirstAccordionOpenedByDefault();		
		g.verifyAccordionBehavior();
		
		
		


	}
}