package Workitems_Queue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.Workitem_Queue_Monitoring;

public class TS_WQ_002 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQ_001";
		testDescription = "Verify whether when there is no data, the following UI will be displayed to the user, \r\n"
				+ "\r\n" + "1. Header\r\n" + "2. Breadcrumbs\r\n"
				+ "3. Work item Queue and User Activity Tab [By default Work Item Queue will  be selected]\r\n"
				+ "4. In Progress grid, Queued work items and Defer to Lane workitems grid.\r\n"
				+ "5. Group - Dropdown field\r\n" + "6. Re-order icon\r\n"
				+ "7.No records found verbiage in all the three work item grids";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_WQ_002() throws Exception {
		Workitem_Queue_Monitoring a = new Workitem_Queue_Monitoring(driver, node);
		a.login_as_local();
		a.verifyNavigationToWorkItemQueue();
		a.verifyDefaultUIAcrossScreens();
		a.verifyNoDataInGridDisplaysNoRecords();

	}

}