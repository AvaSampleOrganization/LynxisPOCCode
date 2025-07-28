package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_041 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_041";
		testDescription = "Verified whether there are no results available for the entered keyword No records found message will be displayed.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_041() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.VerifyNoRecordsDisplayed();
	}                                                         
}