package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_029 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_029";
		testDescription = "Verify the Save and Apply button functionality after selecting any filter."
				+ "On clicking the Save and Apply button the chosed options will be displayed in the filter along with-"
				+ "1. Save Button (Disabled)" + "2. Cancel Button";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_029() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Filter_Navigation();
		a.verifySaveAndApplyFunctions();
	}    

}