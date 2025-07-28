package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_030 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_030";
		testDescription = "Verify whether  on Clicking the Cancel button,  the user will be navigated to the Input/Output page without saving the data.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_030() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Navigate_IO_Screen();
		a.Cancel_Function("Cancel_Button");	
	}                                    
}