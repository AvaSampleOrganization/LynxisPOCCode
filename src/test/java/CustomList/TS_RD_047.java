package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_047 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_047";
		testDescription = "Verify whether if the related results are not available \"No records found\" message will be displayed in the grid on clicking Apply button.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_047() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate(); 
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.click_FilterButton();
		c.areAllFilterElementsDisplayed();
		c.areSaveApplyAndApplyDisabled();
		c.enterCurrentDateInToModifiedDate();
		c.enterCurrentDateInFromModifiedDate();
		c.click_Apply();
		c.isCustomListGridDisplayed();
	}
}