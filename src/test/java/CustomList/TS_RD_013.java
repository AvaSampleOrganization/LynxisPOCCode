package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_013 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_013";
		testDescription = "Verify whether user should able to add only one record as In Primary checkbox checked, if the user tries to add another record as \"In Primary\" checked the previous record should be changed as unchecked.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_013() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.click_AddNewCustomList();
		c.areBreadcrumbsDisplayed();
		c.enterRandomAlphaInListField();
		c.verify_Properties_UncheckGrid();

	}
}