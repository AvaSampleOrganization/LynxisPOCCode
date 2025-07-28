package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_049 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_CL_049";
		testDescription = "Verify whether the number of Saved Filters is displayed in parenthesis and its dynamically changed on addition and deletion of filters.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_CL_049() throws Exception {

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
		c.click_SaveApply();
		c.isFilterNameLabelDisplayed();
		c.enterRandomTextInFilterNameInput();
		c.scrollDown();
		c.click_FilterSave();
		Thread.sleep(4000);
		c.click_FilterButton();
		c.click_SavedFilterTab();
		c.Verify_SavedFilters_Count();

	}
}