package WorkItemQueue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;
import pages.WorkItemQueue;

public class TS_WQM_021 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_WQM_021";
		testDescription = "Verify whether on  clicking the close icon, the filter pane gets closed and the applied filter gets cleared.";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_LM_001() throws Exception {
		
		WorkItemQueue w = new WorkItemQueue(driver, node);
		w.LoginFlow();
		w.navigateToWorkItemQueue();
        w.filterClosefunctionality();
		

	}

}