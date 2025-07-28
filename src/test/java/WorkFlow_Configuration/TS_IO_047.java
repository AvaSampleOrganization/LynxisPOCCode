package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_047 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_047";
		testDescription = "Verify whether the following has the alphabetical sort: Modified By Grid.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_047() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.verifySortFunctionality("ModifiedBy_GridTitle", "ModifiedBy_FirstElement");
	}                                                         
}