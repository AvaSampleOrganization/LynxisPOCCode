package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_113to137 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_113 to 137";
		testDescription = "Verify whether on click of the filter icon, the Advanced Filter pop-up will be displayed with the mentioned UI."
				+ "\"Verify whether the mentioned functionalities in \"\"Created On \"\" date picker field\r\n"
				+ "Verify whether the mentioned functionalities in \"Created On \" date picker field"
				+ "Verify whether the mentioned functionalities in \"Modified On \" date picker field"
				+ "Verify whether the mentioned functionalities in \"Modified On \" date picker field"
				+ "Verify whether on click the clear button the applied filters will be cleared."
				+ "Verify whether on clicking the clear button the Apply button will be in disabled state."
				+ "Verify whether on filling in the required filter and clicking on the apply button the filter results will be displayed in the grid."
				+ "Verify whether if the related results are not available \"No records found\" message will be displayed in the grid on clicking Apply button."
				+ "Verify whether on  clicking the close icon, the filter pane gets closed.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_113to137() throws Exception {

		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate(); 
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.enterTextInSearchInput();
		c.pressEnter();
		waitUntilElementIsDisplayed(30, getLocators("CustomList", "kebabIcon"));
		c.click_kebabIcon();
		waitUntilElementIsDisplayed(30, getLocators("CustomList", "KebabData"));
		c.click_KebabData();
		c.isDataPageDisplayed();
		c.clickDataFilter();
		c.areAllDataElementsDisplayed();
		c.isDataApplyDisabled();
		c.enterCurrentDateInToModifiedDate();
		c.enterCurrentDateInFromModifiedDate();
		c.click_Clear();
		c.enterCurrentDateInToModifiedDate();
		c.enterCurrentDateInFromModifiedDate();
		c.clickDataApply();
		c.clickDataFilter();
		c.isDataCloseIconDisplayed();
		c.clickFilterDataCloseIcon();
		c.isDataFilterTitleNotDisplayed();


	}
}