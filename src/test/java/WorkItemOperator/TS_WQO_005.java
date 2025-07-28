package WorkItemOperator;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkItemOperator;
import pages.WorkItemQueue;

public class TS_WQO_005 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQO_005";
		testDescription = "Verify whether the following UI displayed when the user clicks on the resume queueing button.\r\n"
				+ "\r\n"
				+ "1.Button changed to pause queuing\r\n"
				+ "2.No Work Items icon with Verbiage - \"You will receive a notification if a new work item is queued.\"";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_WQO_001() throws Exception {
		WorkItemOperator w = new WorkItemOperator(driver, node);
		w.LoginFlow();
		w.navigateToOperator();
		w.verifypausequeueingbutton();
		w.click_element("ResumeQueuing");
		
		w.verify_element_isdisplayed("NotificationTick");
		w.verify_element_isdisplayed("NewWorkItem");
		w.verify_element_isdisplayed("AcceptButton");
		w.click_element("AcceptButton");
		w.verify_element_isdisplayed("OperatorworkScreen");
		
       
	}

}