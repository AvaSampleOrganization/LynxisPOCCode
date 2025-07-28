package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_033to39 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_033 to 39";
		testDescription = "Verify whether on click of the filter icon, the Advanced Filter pop-up will be displayed with the mentioned UI."
				+ "\"Verify whether the mentioned functionalities in \"\"Created Date Range \"\" date picker field\r\n"
				+ "Verify whether the mentioned functionalities in \"Created Date Range \" date picker field"
				+ "Verify whether the mentioned functionalities in \"Modified On \" date picker field"
				+ "Verify whether the mentioned functionalities in \"Modified Date Range \" date picker field"
				+ "Verify the Save and Apply button functionality after selecting any filter."
				+ "Verify whether the user is able to perform the mentioned functionalities in \"Filter Name\" field.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_033() throws Exception {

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
		c.enterCurrentDateInToModifiedDate();
		c.enterCurrentDateInFromModifiedDate();
		c.click_SaveApply();
		c.isFilterNameLabelDisplayed();
		c.isFilterNamePlaceholderDisplayed();
		c.isFilterCancelDisplayed();
		scrollToElement(getLocators("CustomList", "FilterSave"), 10);
		c.isFilterSaveDisabled();
		c.verifyAllCombinationsInFiterName();

	}
}