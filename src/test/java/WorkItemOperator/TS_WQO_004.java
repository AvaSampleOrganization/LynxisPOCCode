package WorkItemOperator;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkItemOperator;
import pages.WorkItemQueue;

public class TS_WQO_004 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WQO_004";
		testDescription = "Verify whether the User is displayed as DND in the user activity screen when the user is on DND";
		category = "test";
		testAuthor = "Santhosh";
	}

	@Test
	public void tS_WQO_001() throws Exception {
		WorkItemOperator w = new WorkItemOperator(driver, node);
		w.LoginFlow();
		w.navigateToOperator();
		w.verifyDNDActivityINUserActivity();
        w.searchUserActivity();
        w.verify_element_isdisplayed("DND");
        w.getDNDTimingText();
        w.getUserActivityUserNameText();
       
	}

}