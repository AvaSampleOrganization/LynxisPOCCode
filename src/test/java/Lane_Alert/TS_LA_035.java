package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_035 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_035";
		testDescription = "Verify whether on click the clear button the applied filters will be cleared.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_035() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Filter_Navigation();
		a.Verify_Clear_Filter();
	}     

}