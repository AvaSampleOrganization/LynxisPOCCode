package WorkItemOperator;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkItemOperator;
import pages.WorkItemQueue;

public class TS_WQO_002 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQO_002";
		testDescription = "Verify whether the user's account logged out and navigated to the login screen on clicking the logout option.";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_WQO_001() throws Exception {
		WorkItemOperator w = new WorkItemOperator(driver, node);
		w.LoginFlow();
		w.OperatorUI();
		w.verifylogoutfunctionality();

	}

}