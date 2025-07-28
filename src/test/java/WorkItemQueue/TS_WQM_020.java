package WorkItemQueue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;
import pages.WorkItemQueue;

public class TS_WQM_020 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_WQM_020";
		testDescription = "Verify whether on click of the edit user is able to edit the filter and filter name and save it";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_LM_001() throws Exception {
		
		WorkItemQueue w = new WorkItemQueue(driver, node);
		w.LoginFlow();
		w.navigateToWorkItemQueue();
        w.verifyFilterEdit();
		

	}

}