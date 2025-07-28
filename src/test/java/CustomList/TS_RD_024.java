package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_024 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_024";
		testDescription = "Verify whether the search can be applied for \"Created By\" column in the grid.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_024() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow(); 
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList(); 
		c.isCustomListTitleDisplayed();
		c.SearchFunctionality("CreatedBy_FirstElement", "CreatedBy_SecondElement");
	}
}