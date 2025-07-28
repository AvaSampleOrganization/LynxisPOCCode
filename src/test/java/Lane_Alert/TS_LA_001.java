package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_001 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_001";
		testDescription = "Verify whether user is navigated the Lane Alerts screen on clicking the 'Lane Alert' option form the 'Insights' menu .";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_001() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
	}           

}