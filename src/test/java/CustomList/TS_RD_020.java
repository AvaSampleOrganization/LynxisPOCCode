package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_020 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_020";
		testDescription = "\"Verify whether on entering all the data in the \"\" Add New Refrence Data\"\" form and by clicking on \"\" Cancel\"\" button,  the user will be navigated to the \"\"Refrence Data\"\" grid.\r\n"
				+ "*The entered details will not get saved while clicking on the cancel button.\r\n";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_020() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.click_AddNewCustomList();
		c.areBreadcrumbsDisplayed();
		c.enterRandomAlphaInListField();
		c.enterRandomAlphaInFieldName();
		c.selectDropdownByIndexInFieldType();
		c.click_IsPrimaryCheckBox();
		c.isIsPrimaryCheckBoxSelected();
		c.click_PlusIcon();
		c.isPropertiesGridDisplayed();
		c.click_CancelButton();
		c.isCustomListTitleDisplayed();
	}
}