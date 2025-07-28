package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_042 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_042";
		testDescription = "Verify whether the following has the alphabetical sort: IO Column.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_042() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.verifySortFunctionality("I/O_GridTitle", "IO_FirstElement");
	}                                     
}