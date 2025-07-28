package WorkItemQueue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkItemQueue;

public class TS_WQM_015 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQM_015";
		testDescription = "Verify whether the number of records should be displayed against the Queued  Grid, within parenthesis."
				+ "";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_WQ_013() throws Exception {
		WorkItemQueue w = new WorkItemQueue(driver, node);
		w.LoginFlow();
		w.navigateToWorkItemQueue();
		w.verifyQueuedWorkItemSort();
		w.verifyNumberOfQueuedRecordsDecreased();

	}

}