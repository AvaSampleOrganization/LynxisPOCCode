package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_051 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_051";
		testDescription = "Verify whether the following UI should be displayed in the Lane Alerts Pop-up screen by deafult-\r\n"
				+ "1. Visit ID\r\n"
				+ "2. Site \r\n";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_051() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Verify_LaneAlert_popup();
		a.Verify_LaneAlert_UI();
	}      

}