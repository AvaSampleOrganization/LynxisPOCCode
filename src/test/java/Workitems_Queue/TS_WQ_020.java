package Workitems_Queue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.Workitem_Queue_Monitoring;

public class TS_WQ_020 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQ_020";
		testDescription = "Verify the user is able to export the records from the \"Work item Queue\" grid page.";
		category = "test";
		testAuthor = "Nagaraj";
	}

	@Test
	public void tS_WQ_020() throws Exception {
		Workitem_Queue_Monitoring a = new Workitem_Queue_Monitoring(driver, node);
		a.login_as_local();
		a.verifyNavigationToWorkItemQueue();
		a.verify_UserManagement_ExcelExport();
	}              

}  