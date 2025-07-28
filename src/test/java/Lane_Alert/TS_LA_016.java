package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_016 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_016";
		testDescription = "Verify whether the no record found message displayed if the search record is not found.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_016() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();
		a.Enter_and_Search_Enterkey("test");
		a.verify_element_text("No_Records_Found", "No Lane Found");
	}                                  

}