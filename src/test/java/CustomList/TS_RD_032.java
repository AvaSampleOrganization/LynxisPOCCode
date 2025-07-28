package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_032 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_032";
		testDescription = "Verify whether the no record found message displayed if there is no record found";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_032() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin(); 
		c.isCustomListDisplayed();
		c.clickCustomList(); 
		c.isCustomListTitleDisplayed();
		c.NoRecordsVerification();
	}
}