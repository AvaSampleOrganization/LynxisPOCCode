package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_040 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_040";
		testDescription = "Verify whether the number of Saved Filters is displayed in paranthesis and its dynamically changed on addition and deletion of filters.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_040() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();   
		a.Filter_Navigation();
		a.Verify_SavedFilters_Count();    
	}                               
    
}