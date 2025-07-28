package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_050 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_050";
		testDescription = "Verify whether on clicking the Lane Hyperlink the Lane details pop up will be displayed";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_050() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Verify_LaneAlert_popup();
		

	}  

}