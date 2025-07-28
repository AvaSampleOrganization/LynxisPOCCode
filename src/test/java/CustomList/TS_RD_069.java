package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_069 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_069";
		testDescription = "Verify whether on click of \" Configure\" option under Actions column, user should be navigated to the \" Configure\"  page.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_069() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.click_kebabIcon();
		c.click_KebabConfigure();
		c.isConfigurationsPageDisplayed();

	}
}