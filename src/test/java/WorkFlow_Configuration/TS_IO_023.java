package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_023 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_023";
		testDescription = "Verify whether the user can able to delete a particular record by clicking the respective icon in the action cloumn";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_023() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Navigate_IO_Screen();
		a.Delete_FieldMapping();
	}                      
}