package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_043 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_043";
		testDescription = "Verify whether on click of cancel the filter will close without save and apply in grid.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_043() throws Exception {

		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		Thread.sleep(3000);
		c.click_FilterButton();
		c.areAllFilterElementsDisplayed();
		c.areSaveApplyAndApplyDisabled();
		c.enterCurrentDateInToModifiedDate();
		c.enterCurrentDateInFromModifiedDate();
		c.click_SaveApply();
		c.isFilterNameLabelDisplayed();
		c.enterTextInFilterNameInput();
		c.scrollDown();
		c.click_FilterCancel();

	}
}