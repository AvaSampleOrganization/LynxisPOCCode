package WorkItemQueue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.LaneMonitors;
import pages.WorkItemQueue;

public class TS_WQM_018 extends WebBase {
	@BeforeTest
	public void setValues() {


		testName = "TS_WQM_018";
		testDescription = "Verify whether on providing same filter name again by the user validation will be displayed as-\\\"Filter name already taken\\\"";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_LM_001() throws Exception {
		
		WorkItemQueue w = new WorkItemQueue(driver, node);
		w.LoginFlow();
		w.navigateToWorkItemQueue();
        w.verifyFilternamealreadytaken();
		

	}

}