package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_004 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_004";
		testDescription = "\"Verify whether the user can view the breadcrums in the below format, \r\n"
				+ "\r\n"
				+ " First level menu- Admin - disabled\r\n"
				+ " Second level menu- Refrence Data - On click of \"\" Refrence Data\"\" user navigates to \"\" Refrence Data \"\" grid page\r\n"
				+ " Third Level Menu - Add New Refrence Data - disabled\"";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_004() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.click_AddNewCustomList();
		c.areBreadcrumbsDisplayed();
		c.click_SecondLevelBreadcrumb();
		c.isCustomListTitleDisplayed();
		
	}
}