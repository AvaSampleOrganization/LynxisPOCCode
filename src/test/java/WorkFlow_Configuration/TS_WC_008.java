package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_WC_008 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WC_008";
		testDescription = "Verify that the user can click on the Input/Output breadcrumbs in the Add New I/O screen and successfully navigate to the Workflow Config screen by doing so.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_WC_008() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Verify_Input_Output_Breadcrumb();
	}
}