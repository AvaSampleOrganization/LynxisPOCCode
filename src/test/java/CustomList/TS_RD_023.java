package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_023 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_023";
		testDescription = "Verify whether the search can be applied for \"List\" column in the grid.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_023() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList(); 
		c.isCustomListTitleDisplayed();
		c.SearchFunctionality("List_FirstElement", "List_SecondElement");
	}
}