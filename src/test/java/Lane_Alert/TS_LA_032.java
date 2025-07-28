package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_032 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_032";
		testDescription = "Verify whether on click of Save the filter will be saved and records will be displayed in the grid.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_032() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Filter_Navigation();
		a.verifySavedFilterIsDisplayedInGrid();	   
	}          

}