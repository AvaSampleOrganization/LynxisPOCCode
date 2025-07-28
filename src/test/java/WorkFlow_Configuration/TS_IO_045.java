package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_045 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_045";
		testDescription = "Verify whether the following has the alphabetical sort: Associated Workflows Grid.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_045() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.verifySortFunctionality("AssociatedWorkflows_GridTitle", "AssociatedWorkflows_FirstElement");
	}                                                
}