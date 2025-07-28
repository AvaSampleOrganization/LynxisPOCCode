package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_014 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_014";
		testDescription = "Verify whether on clicking \" +\" button, edit and delete icon will be displayed to the user under actions column";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_014() throws Exception {
		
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
		c.isEditIconDisplayed();
		c.isDeleteIconDisplayed();

	}
}