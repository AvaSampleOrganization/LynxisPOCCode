package CustomList;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.ReferenceData;
import ProjectSpecificBase.WebBase;
import pages.GroupManagementOnPrem;

public class TS_RD_076to92 extends WebBase {

	@BeforeTest
	public void setValues() {

		testName = "TS_RD_076 to 92";
		testDescription = "Verify whether  # of Records \"Dropdown\" of  \"Total \"Records\" count available  will be displayed in the grid."
				+ "Verify whether search  is applied in the grid the results count will be displayed based on it.\r\n"
				+ "Verify whether by default 10 records should be selected, in the dropdown."
				+ "Verify whether the following should be the dropdown values-\r\n"
				+ "*10\r\n"
				+ "*20\r\n"
				+ "*30\r\n"
				+ "*40\r\n"
				+ "*50\r\n"
				+ "*100"
				+ "Verify whether on hovering the options, it should be highlighted"
				+ "Verify whether  based on the selected option the number of records is displayed in the grid"
				+ "Verify whether scroll should be displayed if more than 10 records are selected."
				+ "Verify whether the pagination gets displayed when the number of records exceeds "
				+ "Verify whether the pagination  is in hidden mode/disabled mode when there is less than \"X\" \"Reports\" in the grid ."
				+ "Verify whether the numerical page numbers are displayed like 1,2,..."
				+ "Verify the user is able to click each page number."
				+ "Verify whether  the \"<\" button is in disabled mode when the user is in first page."
				+ "Verify whether the \"<\" button is enable when the user is in 2nd page or more than that."
				+ "Verify whether while user click on the \"<\" button the previous page is displayed"
				+ "Verify whether the  \">\" button  is  enable when the grid has more than \"10\" entity."
				+ "Verify whether  the “>” button  is disable when the user is in last page of the grid."
				+ "Verify whether while user click on the \">\" button the next page is displayed.";
		category = "Functional";
		testAuthor = "Nagaraj";
	}

	@Test
	public void runTS_RD_076to92() throws Exception {
		
		ReferenceData c = new ReferenceData(driver, node);
		c.openBrowserAndNavigate();
		c.executeWorkflow();
		c.click_Admin();
		c.isCustomListDisplayed();
		c.clickCustomList();
		c.isCustomListTitleDisplayed();
		scrollToElement(getLocators("CustomList", "GridRecords"), 10);
		c.isGridRecordsDisplayed();
		c.isBydefault10Displayed();
		c.click_RecordDropdown();
		c.are10And20ElementsDisplayed(); 
		c.verifyScrollBarForRecordDropdownValues();
		c.click_10();
		c.isPaginationDisplayed();
		c.isPagination1Displayed(); 
		c.isPreviousPaginationDisabled();
		waitUntilElementIsDisplayed(30, getLocators("CustomList", "Next"));
		c.click_Next();
		c.isPreviousAccordionEnabled();
		c.isNextDisabledDisplayed();
		c.click_PrevAccordion();

	}
}