package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_001 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_001";
		testDescription = "Verify whether the mentioned UI is displayed in the Custom List\" screen with no record-"
				+ "\" Header \r\n"
				+ " Breadcrums \r\n"
				+ " Title - Refrence Data\r\n"
				+ " Reorder column icon \r\n"
				+ " \"\" + New Refrence Data\"\" button\r\n"
				+ " Following columns in the grid, \r\n"
				+ "* List \r\n"
				+ "* Table Name\r\n"
				+ "* Fields \r\n"
				+ "* Created By \r\n"
				+ "* Modified By \r\n"
				+ "* Actions \r\n"
				+ " \"\"No Refrence Data Found\"\" in bold along with the text as- \"\"Refrence Data will be listed once created\"\" should be be displayed to the user\"";
		category = "UI";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_001() throws Exception {
		
		ReferenceData r = new ReferenceData(driver, node);
		r.openBrowserAndNavigate();
		r.executeWorkflow();
		r.click_Admin();
		r.isCustomListDisplayed();
		r.clickCustomList();
		r.areAllElementsDisplayed();
		
	}
}