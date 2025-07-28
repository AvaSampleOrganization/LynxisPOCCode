package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_031 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_031";
		testDescription = "Verify whether on providing same filter name again by the user validation will be displayed as-\"Filter name already taken\".";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_031() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Filter_Navigation();
		a.Verify_ExistingFilter_Validation();	   
	}  

}