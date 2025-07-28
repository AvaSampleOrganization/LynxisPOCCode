package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_065 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_065";
		testDescription = "Verify whether the default filter will me marked with \"Default\" tag & Against each filter three vertical icons will be displayed.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_065() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.SavedFilterDefaultSettings();  
	}         
}