package WorkItemQueue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkItemQueue;

public class TS_WQM_008 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQM_008";
		testDescription = "Verify whether against each work item the following details displayed based on the arrival of the work item in the in progress grid\r\n"
				+ " 1.Work item Name\r\n"
				+ " 2.Date- \"MM/DD/YYYY Hrs: Mins AM/PM [Time zone customized for the user in the user profile ]\r\n"
				+ " 3.Time- Hrs: Mins AM/PM\r\n"
				+ "";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_WQ_001() throws Exception {
		WorkItemQueue w = new WorkItemQueue(driver, node);
		w.LoginFlow();
		w.navigateToWorkItemQueue();
		w.verifyWorkItemNameDateAndTime();
		w.verifyAndRetrieveWorkItemQueueGridElements();

	}

}