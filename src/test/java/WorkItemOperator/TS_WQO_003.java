package WorkItemOperator;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkItemOperator;
import pages.WorkItemQueue;

public class TS_WQO_003 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQO_003";
		testDescription = "Verify whether the following details displayed in the Operator Console screen on clicking the pause queueing button.\r\n"
				+ "1. Pause queue button changed to resume queueing.\r\n"
				+ "2. - DND icon with Verbiage - \"You are on DND Resume queuing to receive notification for new work items.\"";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_WQO_001() throws Exception {
		WorkItemOperator w = new WorkItemOperator(driver, node);
		w.LoginFlow();
		w.navigateToOperator();
		w.verifypausequeueingbutton();
		w.isAcceptButtonDisplayed();

	}

}