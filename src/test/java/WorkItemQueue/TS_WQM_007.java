package WorkItemQueue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkItemQueue;

public class TS_WQM_007 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQM_007";
		testDescription = "Verify whether  the user clicks on the up arrow in the sort icon the column will be sorted in ascending order and on clicking the down arrow the column will be sorted in descending order in Inprogress work items grid."
				+ "";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_WQ_007() throws Exception {
		WorkItemQueue w = new WorkItemQueue(driver, node);
		w.LoginFlow();
		w.navigateToWorkItemQueue();
		w.verifyInprogressWorkItemSort();
		w.verifyInprogessWorkItemSortDescendingOrder();
		w.verifyInprogressSiteSortAlphabeticalOrder();
		w.verifyInprogressLaneSortAlphabeticalOrder();
		w.verifyInprogressTimeSortWithCustomFormat();

	} 
 
}