package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_145 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_145";
		testDescription = "Verify whether on click of \" X\" button, user will be navigated to the previous page and updated details will not get saved.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_145() throws Exception {

		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate(); 
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.enterTextInSearchInput();
		c.pressEnter();
		c.click_kebabIcon();
		c.click_KebabData();
		c.isDataPageDisplayed();
		// Wait for download icon
		Thread.sleep(3000);
		c.clickDownloadIcon();
		c.isImportDisabled();
		c.clickDataCloseIcon1();
		c.isImportNotDisplayed();
		c.isDataPageDisplayed();
		
		
	}

	
	
}