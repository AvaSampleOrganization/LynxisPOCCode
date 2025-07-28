package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_052 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_052";
		testDescription = "Verify whether on clicking on the clear button the applied filters will be cleared.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_052() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Verify_ClearFilter();    
	}                                                                                   
}