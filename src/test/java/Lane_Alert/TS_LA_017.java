package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_017 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_017";
		testDescription = "Verify whether the  following details will be displayed in the reorder popup with the check box\r\n"
				+ "*Lane Status \r\n"
				+ "*CDL #\r\n"
				+ "*License Plate #\r\n"
				+ "*Work Item \r\n"
				+ "* Work Item Status \r\n"
				+ "* Operator \r\n"
				+ "2. Restore defaults- Button";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_017() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Verify_Reorder_UI();
	}                               

}