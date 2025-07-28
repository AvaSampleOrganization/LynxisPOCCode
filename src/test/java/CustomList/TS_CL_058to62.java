package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_CL_058to62 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_CL_058to62";
		testDescription = "Verify whether on click of the column reorder icon, the following columns and UI will be displayed with checkbox and drag and drop icon, in reorder pop-up-\r\n"
				+ "\r\n"
				+ " Fields\r\n"
				+ " Created By\r\n"
				+ " Modified By";
		category = "Functional";
		testAuthor = "Santhosh";
	}

	@Test
	public void runTS_CL_058() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		Thread.sleep(3000);
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.click_ColumnReorderIcon();
		c.verify_Reorder_fields();
		c.dragFields();
		c.click_CustomListTitle();
		//c.isFieldsNotDisplayed();
		c.isCustomListGridDisplayed();
		c.click_ColumnReorderIcon();
		c.click_RestoreDefault();
		c.click_CustomListTitle();
		c.areAllElementsDisplayed();
		
		
		
		
		

		
		
		
		
		

		
		
		
		
		
		
		
		
		
		
		


	}
}