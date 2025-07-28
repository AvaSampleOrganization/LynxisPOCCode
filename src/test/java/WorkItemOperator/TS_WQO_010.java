package WorkItemOperator;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkItemQueue;

public class TS_WQO_010 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQ0_010";
		testDescription = "Verify whether the user name is not displayed in the assign popup to assign workitem by supervisor when the user is on DND."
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

	}

}