package WorkFlow_Configuration;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.WorkFlow_Configuration;

public class TS_IO_035 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_IO_035";
		testDescription = "Verify whether user  can view the  menu's in the breadcrumbs"
				+ "1. First level menu- Admin(diabled)."
				+ "2. Second level menu- Work Flow Configurations(diabled)";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_IO_035() throws Exception {
		WorkFlow_Configuration a = new WorkFlow_Configuration(driver, node);
		a.login_as_local();
		a.WorkFlow_Configuration_Navigation();
		a.Verify_WorkFlowBreadcrumbs();	
	}                                      
}