package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_002 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_002";
		testDescription = "\"Verify whether the user can view the breadcrums in the below format, \r\n"
				+ "\r\n"
				+ " First level menu- Admin - disabled\r\n"
				+ " Second level menu- Refrence Data - disabled\"";
		category = "UI";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_002() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.click_AddNewCustomList();
		c.areBreadcrumbsDisplayed();
		c.areAllElementsDisplayedInAddNewCustomList();
		
	}
}