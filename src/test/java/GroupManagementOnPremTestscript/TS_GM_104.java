package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_104 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_104";
		testDescription = "Verify whether the user can able to perform the functionalities in Shift Name dropdown,";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_104() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
	    g.verifyGroupManagementTitleIsDisplayed();
		g.clickEditIcon();
		g.verifyShiftNameIsDisplayed();
		g.verifyShiftNameDropdownFunctionalities(); 
		//g.shiftDropdownScroll();
	}
} 