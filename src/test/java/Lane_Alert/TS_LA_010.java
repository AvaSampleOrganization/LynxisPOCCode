package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_010 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_010";
		testDescription = "Verify whether the search results is displayed by clicking the search icon.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_010() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Enter_and_Search("OCR Visit Matchup");
	}                         

}