package WorkItemQueue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkItemQueue;

public class TS_WQM_012 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQM_012";
		testDescription = "Verify the UI displayed in the Assign popup"
				+ "";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_WQ_012() throws Exception {
		WorkItemQueue w = new WorkItemQueue(driver, node);
		w.LoginFlow();
		w.navigateToWorkItemQueue();
		w.verifyAssignPeopleUI();
		w.verifyAssignFunctionality();

	}

}