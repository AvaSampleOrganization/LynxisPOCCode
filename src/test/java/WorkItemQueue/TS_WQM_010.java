package WorkItemQueue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkItemQueue;

public class TS_WQM_010 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQM_010";
		testDescription = "Verify whether the High Priority work items will get queued at the top, when queued time is high in Queued work items grid."
				+ "";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_WQ_010() throws Exception {
		WorkItemQueue w = new WorkItemQueue(driver, node);
		w.LoginFlow();
		w.navigateToWorkItemQueue();
		w.verifyHighPriorityWorkItem();
		w.verifyQueuedWorkItemNameDateAndTime();

	}

}