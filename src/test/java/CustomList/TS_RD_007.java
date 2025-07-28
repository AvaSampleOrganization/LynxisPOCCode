package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_007 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_007";
		testDescription = "Verify whether the Field Type dropdown field is populated with static values \r\n"
				+ "   String\r\n"
				+ "   Boolean\r\n"
				+ "   Float\r\n"
				+ "   Date\r\n"
				+ "* On hovering each value, it gets highlighted.\r\n"
				+ "*  Placeholder - Select";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_007() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.click_AddNewCustomList();
		c.areBreadcrumbsDisplayed();
		c.verifyFieldTypeDropdown();
		
		

	


	}
}