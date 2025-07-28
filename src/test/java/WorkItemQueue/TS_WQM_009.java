package WorkItemQueue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkItemQueue;

public class TS_WQM_009 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQM_009";
		testDescription = "Verify whether on click the action icons in In Progress work item grid the following options will be displayed-\"Take Work Item\" and \"Escalate to Customer\""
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
		w.clickActionIcon();

	}

}