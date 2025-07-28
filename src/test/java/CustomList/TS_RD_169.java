package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_169 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_169";
		testDescription = "Verify whether Initially Add button will be disabled, it will not be enabled without filling all the mandatory fields and atleast one record in property inline grid.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_169() throws Exception {

		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();  
		c.executeWorkflow(); 
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.click_kebabIcon();
		c.click_KebabConfigure();
		c.isConfigurationsbreadcrumbDisplayed();
		c.isConfigurationsPageDisplayed();
		c.ConfigAddButtonVerification();

	}
}