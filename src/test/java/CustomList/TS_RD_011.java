package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_011 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_011";
		testDescription = "Verify whether on click of \" +\" button, entered data will be saved in the properties grid and if the Is Primary is checked it should be reflected in the Grid Column Checkbox.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_011() throws Exception {
		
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

	}
}