package WorkItemOperator;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkItemOperator;
import pages.WorkItemQueue;

public class TS_WQO_012 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQO_008";
		testDescription = "Verify whether the work item is accepted and the work item screen navigated on pressing the space bar .";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_WQO_001() throws Exception {
		WorkItemOperator w = new WorkItemOperator(driver, node);
		w.LoginFlow();
		w.navigateToOperator();
		w.verify_element_isdisplayed("AcceptButton");
		w.pressSpaceKey();
		w.verify_element_isdisplayed("OperatorworkScreen");
		
       
	}

}