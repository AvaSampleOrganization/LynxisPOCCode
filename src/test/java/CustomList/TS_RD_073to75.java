package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_073to75 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_073 to 75";
		testDescription = "Verify whether sort will not be displayed if there is no more than one record."
				+ "\"Verify whether user can sort the following fields in ascending to descending with alphabetical sort, \r\n"
				+ "\r\n"
				+ " List \r\n"
				+ " Created By \r\n"
				+ " Modified By\""
				+ "\"Verify whether user can sort the following fields in descending to ascending with alphabetical sort, \r\n"
				+ "\r\n"
				+ " List \r\n"
				+ " Created By \r\n"
				+ " Modified By\"";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_073to75() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.isListSortIconDisplayed();
		Thread.sleep(3000);
		c.click_ListGrid();
		Thread.sleep(3000);
		c.click_ListGrid();
		c.verifyListForAlphabeticalSortAscending();
		Thread.sleep(3000);
		c.click_ListGrid();
		c.verifyListForAlphabeticalSortDescending();
	}
}