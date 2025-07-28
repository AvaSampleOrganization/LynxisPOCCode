package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_048 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_048";
		testDescription = "1. The following has the alphabetical sort\r\n" + " *Lane Status \r\n" + "*Driver Name \r\n"
				+ "*Work Item \r\n" + "* Work Item Status \r\n" + "* Operator \r\n"
				+ "2. On clicking the up arrow in the sort icon the column will be sorted in ascending order and on clicking the down arrow the column will be sorted in descending order.\r\n"
				+ "3.On clicking the column header also performs the sort functionality.\r\n"
				+ "4.Sort can be applied to search results. Sort can be applied for filtered results. ";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_048() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.verifySortFunctionality("Lane_Grid_Title", "Lane_FirstElement");
		a.verifySortFunctionality("WorkItem_Grid_Title", "Workitem_FirstElement");
		a.verifySortFunctionality("WorkItem_Status_Grid_Title", "Workitems_Status_FirstElement");
	}            

}