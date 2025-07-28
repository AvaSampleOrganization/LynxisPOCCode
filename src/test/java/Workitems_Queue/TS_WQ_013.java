package Workitems_Queue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.Workitem_Queue_Monitoring;

public class TS_WQ_013 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQ_013";
		testDescription = "Verify whether against each work item the following details displayed based on the arrival- -\r\n"
				+ "1. Work item Name\r\n"
				+ "2. Date- \"MM/DD/YYYY Hrs: Mins AM/PM [Time zone customized for the user in the user profile ]\r\n"
				+ "3. Time- Hrs: Mins AM/PM\r\n" + "";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_WQ_013() throws Exception {
		Workitem_Queue_Monitoring a = new Workitem_Queue_Monitoring(driver, node);
		a.login_as_local();
		a.verifyNavigationToWorkItemQueue();
		a.verifyDetailsDisplayedInProgressWorkItemsGrid("Workitem_Queue_Monitoring","In_Progress_Time_FirstElement");
	}

}