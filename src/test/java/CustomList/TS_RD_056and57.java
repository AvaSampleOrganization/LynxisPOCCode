package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_056and57 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_056 and 57";
		testDescription = "Verify whether on  clicking the close icon, the filter pane gets closed and the applied filter gets cleared."
				+ "\"Verify whether on checking the \"\"Show deleted items\"\" in filter. the deleted items will be restored in the grid and only deleted records will be displayed in mentioned UI-\r\n"
				+ " All the delete records are highlighted in red color with \"\"Restore\"\" icon.\r\n";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_056and57() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		Thread.sleep(4000);
		c.click_FilterButton();
		c.click_FilterClose();
		c.click_FilterButton();
		c.click_DeletedItemCheckbox();
		c.click_Apply();
		c.isCustomListGridDisplayed();
		c.isFilterTabNotDisplayed();
	}
}