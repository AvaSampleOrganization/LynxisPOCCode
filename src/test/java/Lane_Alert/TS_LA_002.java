package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_002 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_002";
		testDescription = "Verify whether the following details will be displayed to the user in the Lane Alert when there is no record-";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_002() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Verify_UI_Lane_Alert();
	}               

}