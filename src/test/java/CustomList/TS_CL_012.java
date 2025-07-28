package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_CL_012 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_CL_012";
		testDescription = "Verify whether on click of \" +\" button, entered data will be saved in the properties grid and for Is Primary is checked it should be displayed as \"True\"";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_CL_012() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		Thread.sleep(3000);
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
		//c.isTrueElementDisplayed();
		c.verify_Properties_UncheckGrid();
		
		
		
		
		
		
		
		
		


	}
}