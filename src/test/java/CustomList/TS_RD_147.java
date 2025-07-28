package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_147 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_147";
		testDescription = "Verify whether on click of \" Export\" button, all the details in the grid will be exported in \"Xlsx\" format and following toast message will be displayed to the user \" \"The data for 'List name' has been successfully exported.\", and the record will be exported in xlsx format.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_147() throws Exception {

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
		c.clickUploadIcon();
		c.isExportToastMessageDisplayed();
		
		
	}

	
	
}