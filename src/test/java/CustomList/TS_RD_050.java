package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_050 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_050";
		testDescription = "Verify whether initially the first saved filter will be marked as \"Default\" tag and against each filter vertical icons are displayed.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_050() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		//Thread.sleep(2000);
		c.click_FilterButton();
		c.areSaveApplyAndApplyDisabled();
		c.click_DeletedItemCheckbox();
		c.click_SaveApply();
		c.enterTextInFilterNameInput();
		c.enterRandomTextInFilterNameInput();
		c.click_FilterSave();
		c.scrollUp();
		c.click_FilterButton();
		//Thread.sleep(3000);
		c.click_SavedFilterTab1();
		c.click_ThreeDots();
		c.performAllActions();
		c.click_SetAsDefault();
		c.click_element("CustomListTitle");
		c.click_FilterButton();
		c.click_SavedFilterTab1();
		c.isDefaultDisplayed();
		c.click_ThreeDots();
		c.click_FilterDelete();
	}
}