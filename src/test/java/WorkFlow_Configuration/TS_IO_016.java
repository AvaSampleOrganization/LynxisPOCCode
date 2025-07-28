package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_016 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_016";
		testDescription = "Verify whether under the Action column the + icon should be disable state initially.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_016() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Navigate_IO_Screen();
		a.PlusButton_DisabledInitially();
	}             
}