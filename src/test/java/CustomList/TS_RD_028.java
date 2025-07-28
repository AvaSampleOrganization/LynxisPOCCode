package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_028 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_028";
		testDescription = "Verify whether the like search is displayed for the entered keywords.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_028() throws Exception {
		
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