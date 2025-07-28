package WorkItemOperator;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkItemOperator;
import pages.WorkItemQueue;

public class TS_WQO_007 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQO_007";
		testDescription = "Verify whether the user status will be working in the user activity screen when the user have accepted the work item";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_WQO_001() throws Exception {
		WorkItemOperator w = new WorkItemOperator(driver, node);
		w.LoginFlow();
		w.navigateToOperator();
		w.click_element("Operations");
		w.click_element("UserActivity");
		w.verify_element_isdisplayed("Working");
		
		
       
	}

}