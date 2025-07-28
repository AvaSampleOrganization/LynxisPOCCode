package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_093to95 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_093 to 95";
		testDescription = "\"Verify whether on click of \"\" Data\"\" option under Actions column, user should be navigated to the \"\" Data\"\"  page with the following UI and details, \r\n"
				+ "\"* Header \r\n"
				+ "* Breadcrums \r\n"
				+ "* Title with back icon : List name - Data\r\n"
				+ "* Filter \r\n"
				+ "* Import \r\n"
				+ "* Export \r\n"
				+ "* Grid Columns - Field names associated in grid will be dynamically displayed as column names in the \"\"Data\"\" grid. \r\n"
				+ "* Created By \r\n"
				+ "* Modified By \r\n"
				+ "* Actions - \"\"+\"\" \r\n"
				+ "* # of records\""
				+ "\"Verify whether the user can view the breadcrums in the below format, \r\n"
				+ "\r\n"
				+ " First level menu- Admin - Disabled\r\n"
				+ " Second level menu- Refrence Data - On click, user navigates to Refrence Data grid page\r\n"
				+ " Third Level - List Name  - user navigates to list page\r\n"
				+ " Fourth Level - Data  - Disabled\""
				+ "Verify whether on click of \" <-\" icon, user navigated back to the \" Refrence Data\" grid page.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_093to95() throws Exception {

		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		c.click_kebabIcon();
		waitUntilElementIsDisplayed(30, getLocators("CustomList", "KebabData"));
		c.click_KebabData();
		c.isDataPageDisplayed();
		c.isDataAdminDisplayed();
		c.isDataCustomListDisplayed();
		c.isDataDisplayed();
		c.verifyAllElementsDisplayed();
		c.clickDataCustomList();
		c.isCustomListTitleDisplayed();
		waitUntilElementIsDisplayed(30, getLocators("CustomList", "KebabData"));
		c.click_kebabIcon();
		waitUntilElementIsDisplayed(30, getLocators("CustomList", "KebabData"));
		c.click_KebabData();
		c.isDataPageDisplayed();
		c.clickBackIcon();
		c.isCustomListTitleDisplayed();

	}
}