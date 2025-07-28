package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_045 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_045";
		testDescription = "Verify whether on click of \"Set as Default\" the filter will be marked as \"Default\" tag and the tag should be removed for the previously marked filter. ";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_045() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();   
		a.Filter_Navigation();
		a.Verify_SetAsDefault_SavedFilter();  
	}                                      
       
}