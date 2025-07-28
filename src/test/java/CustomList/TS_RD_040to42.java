package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_040to42 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_CL_040 to 42";
		testDescription = "Verify whether on providing same filter name again by the user validation will be displayed as-\"Filter name already taken\"."
				+ "Verify whether on click of Save the filter will be saved and records will be displayed in the grid."
				+ "Verify whether the Save and Apply filters are displayed under, Save Filters tab.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_CL_040to42() throws Exception {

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
		c.enterTextInFilterNameInput();
		c.scrollDown();
		c.click_FilterSave();
		Thread.sleep(4000);
		c.scrollUp();
		c.click_FilterButton();
		c.click_SavedFilterTab();
		c.isFilterNameValueDisplayed();
		c.scrollUp();
		c.click_ThreeDots();
		c.click_FilterDelete();

	}
}