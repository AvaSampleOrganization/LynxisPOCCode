package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_051to53 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_051 to 53";
		testDescription = "Verify whether on hovering the vertical icons the following options are displayed-\r\n"
				+ " Edit\r\n"
				+ " Delete\r\n"
				+ " Set as Default"
				+ "Verify whether on click of the edit the user is able to edit the filter and filter name and save it"
				+ "Verify whether on click of delete the saved filter will be deleted";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_051to53() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.click_FilterButton();
		c.areSaveApplyAndApplyDisabled();
		c.click_DeletedItemCheckbox();
		c.click_SaveApply();
		c.enterTextInFilterNameInput();
		c.enterRandomTextInFilterNameInput();
		c.click_FilterSave();
		c.scrollUp();
		c.click_FilterButton();
		c.click_SavedFilterTab1();
		Thread.sleep(5000);
		c.click_ThreeDots();
		c.performAllActions();
		c.click_FilterEdit();
		scrollToElement(getLocators("CustomList", "SaveApply"), 10);
		c.click_SaveApply();
		c.enterRandomTextInFilterNameInput();
		c.click_FilterUpdate();
		Thread.sleep(3000);
		c.scrollUp();
		c.click_FilterButton();
		c.click_SavedFilterTab1();
		Thread.sleep(3000);
		c.click_ThreeDots();
		c.click_FilterDelete();

	}
}