package Workitems_Queue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Login_Gate;
import pages.Workitem_Queue_Monitoring;

public class TS_WQ_001 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQ_001";
		testDescription = "Verify whether on clicking the \"Operations\" menu and by selecting the \"Work item queue & User Activity\" submenu, the user will be navigated to this screen with the following UI\r\n"
				+ "\r\n" + "1. Header\r\n" + "2. Breadcrumbs\r\n"
				+ "3. Tab : Work Item queue and User Activity - By default, WorkItem queue will be selected\r\n"
				+ "4. Group Dropdown Field - MND , DDL, Dynamic values , ANS\r\n" + "5. Filter \r\n"
				+ "6. Grid Title - InProgress Work Items ( Dynamic Count )\r\n" + "\r\n" + "* Work Item \r\n"
				+ "* Inprogress Lane \r\n" + "* Site \r\n" + "* Lane \r\n" + "* Assigned To \r\n"
				+ "* Action - Take Over Work Item and Escalate to Customer\r\n" + "7. Reorder columns icon\r\n" + "\r\n"
				+ "8. Grid Title - Queued Work Items ( Dynamic Count )\r\n" + "\r\n" + "* Work Item \r\n"
				+ "* Queued Time\r\n" + "* Site \r\n" + "* Lane \r\n" + "* Action - Take Over Work Item and Assign\r\n"
				+ "9. Reorder columns icon\r\n" + "\r\n"
				+ "10. Grid Title - Escalate to Lane Work Items ( Dynamic Count )\r\n" + "\r\n" + "* Work Item \r\n"
				+ "* Queued Time\r\n" + "* Site \r\n" + "* Lane \r\n"
				+ "* Action - Take Over Work Item and Assign, Delete\r\n" + "9. Reorder columns icon\r\n" + "\r\n"
				+ "\r\n" + "\r\n" + "\r\n" + "\r\n" + " \r\n" + "\r\n" + "";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_WQ_001() throws Exception {
		Workitem_Queue_Monitoring a = new Workitem_Queue_Monitoring(driver, node);
		a.login_as_local();
		a.verifyNavigationToWorkItemQueue();
		a.verifyWorkItemsQueueUI();

	}

}