package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_038 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_038";
		testDescription = "Verify whether if the related results are not available \"No records found\" message will be displayed in the grid on clicking Apply button.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_038() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();   
		a.Filter_Navigation();
		a.Verify_NoRecords_Filter();  
	}              
    
}