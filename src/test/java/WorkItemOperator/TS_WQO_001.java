package WorkItemOperator;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkItemOperator;
import pages.WorkItemQueue;

public class TS_WQO_001 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQO_001";
		testDescription = "Verify whether the following UI will be displayed in the Operator Console Screen.";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_WQO_001() throws Exception {
		WorkItemOperator w = new WorkItemOperator(driver, node);
		w.LoginFlow();
		w.OperatorUI();

	}

}