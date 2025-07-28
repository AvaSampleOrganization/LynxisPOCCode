package WorkItemQueue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;
import pages.WorkItemQueue;

public class TS_WQM_019 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_WQM_019";
		testDescription = "Verify whether on click of cancel the filter will close without save and apply in grid.";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_LM_001() throws Exception {
		
		WorkItemQueue w = new WorkItemQueue(driver, node);
		w.LoginFlow();
		w.navigateToWorkItemQueue();
        w.verifyCancelandClearfilterfunctionality();
		

	}

}