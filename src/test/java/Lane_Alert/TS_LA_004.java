package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_004 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_004";
		testDescription = "Verify whether the following breadcrumbs displayed:\r\n"
				+ "1. First level menu- Insights ( Read Only Mode)\r\n"
				+ "2. Second level menu- Lane Alerts ( Read Only Mode)\r\n";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_004() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Verify_Breadcrumbs();
	}                 

}