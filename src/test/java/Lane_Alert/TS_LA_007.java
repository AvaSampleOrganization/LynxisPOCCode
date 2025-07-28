package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_007 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_007";
		testDescription = "Verify whether the search can be applied for License Plate # column in the grid";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_007() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Verify_Search("License_Plate_Second_Element","License_Plate_First_Element");
	}                   

}