package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_036 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_036";
		testDescription = "Verify whether on clicking the (View I/O) back icon, the user will be navigated to the I/O grid page.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_036() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Navigate_IO_Screen();
		a.Cancel_Function("BackIcon");	
	}                                        
}