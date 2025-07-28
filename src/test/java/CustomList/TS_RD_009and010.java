package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_009and010 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_009 and 010";
		testDescription = "Verify whether on Clicking the \" Is Primary\" checkbox, the field will be considered as the primary field of the List. "
				+ "Verify whether on unchecking  the \" Is Primary\" checkbox, the field will not be considered as the primary field of the List. ";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_009() throws Exception {
		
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
		c.isIsPrimaryCheckBoxNotSelected();
		c.click_IsPrimaryCheckBox();
		c.isIsPrimaryCheckBoxSelected();
		
	


		
		


	}
}