package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_WC_005 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_WC_005";
		testDescription = "Verify the UI elements in the Filter Component.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_WC_005() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Filter_UI();     
	}                                    
}     