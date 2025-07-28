package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_070to72 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_070 to 72";
		testDescription = "\"Verify whether on click of \"\" Delete\"\" option under Actions column, confirmation message will be displayed  as- \"\"The \"\"Name of the Refrence Data\"\" is associated with active workflow do you still want to delete it?, with \"\"Yes\"\" and \"\"No\"\" button.\r\n"
				+ "\"Verify whether on click of \" Yes\" option in the delete confirmation popup, record will be deleted from the grid "
				+ "Verify whether on click of \" No\" option in the delete confirmation popup, record will be not be deleted from the grid.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_070to72() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.click_kebabIcon();
		c.click_KebabDelete();
		c.verifyAllDeletePopupElementsDisplayed();
		c.click_No();
		c.isYesNotDisplayed();
	}
}