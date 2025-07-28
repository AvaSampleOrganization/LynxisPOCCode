package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_044and45 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_044 and 45";
		testDescription = "Verify whether on click the clear button the applied filters will be cleared."
				+ "Verify whether on clicking the clear button the Apply button will be in disabled state.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_044() throws Exception {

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
		c.enterCurrentDateInToInput1();
		c.enterCurrentDateInFromInput1();
		c.click_Clear();
		c.areSaveApplyAndApplyDisabled();

	}
}