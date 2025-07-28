package Workitems_Queue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.Workitem_Queue_Monitoring;

public class TS_WQ_017 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQ_017";
		testDescription = "Verify whether the In Progress time will be displayed with a clock icon in a tag format, and based on the colour codes configured in SLA the tag colours are represented in In Progress workitem grid.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_WQ_017() throws Exception {
		Workitem_Queue_Monitoring a = new Workitem_Queue_Monitoring(driver, node);
		a.login_as_local();
		a.verifyNavigationToWorkItemQueue();
		a.verifyInProgressTimeDisplayWithClockIconAndSlaColorCoding();
	}

}  