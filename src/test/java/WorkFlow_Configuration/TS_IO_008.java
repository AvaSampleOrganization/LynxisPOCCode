package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_008 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_008";
		testDescription = "Verify whether the following options will be displayed about the type.\r\n"
				+ "1. Screen I/O\r\n" + "2. Device I/O\r\n" + "By default, Screen I/O will be selected.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_008() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Navigate_IO_Screen();
		a.IOTypes();
	}
}