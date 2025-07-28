package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_WC_007 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WC_007";
		testDescription = "Verify the Add New I/O Button.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_WC_007() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.AddIO();     
	}                                                      
}        