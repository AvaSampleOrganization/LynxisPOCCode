package WorkItemOperator;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkItemQueue;

public class TS_WQO_014 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQ0_014";
		testDescription = "Verify whether the user navigated to the Operator Console page if the work item completed."
				+ "";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_WQ_014() throws Exception {
		WorkItemQueue w = new WorkItemQueue(driver, node);
		w.LoginFlow();
		w.navigateToOperatorConsole();
		

	}


}