package GroupManagementOnPremTestscript;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_GM_089 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_GM_089";
		testDescription = "Verify whether on click of the \"Restore\" icon the record will be restored in grid.";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_GM_090() throws Exception {

		GroupManagementOnPrem g = new GroupManagementOnPrem(driver, node);
		g.openBrowserAndNavigate();
		g.login();
		g.verifyGroupManagementTitleIsDisplayed();
		g.verifyRecordRestoredInGrid();

	}
} 