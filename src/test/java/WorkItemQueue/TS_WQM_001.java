package WorkItemQueue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkItemQueue;

public class TS_WQM_001 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQM_001";
		testDescription = "Verify the UI displayed in the work item supervisor screen.\r\n" + "";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_WQ_001() throws Exception {
		WorkItemQueue w = new WorkItemQueue(driver, node);
		w.LoginFlow();
		w.WorkItemQueueUI();

	}

}