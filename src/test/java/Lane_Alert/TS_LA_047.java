package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_047 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_047";
		testDescription = "Verify whether on  clicking the close icon, the filter pane gets closed and the applied filter gets cleared.";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_047() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();   
		a.Filter_Navigation();
		a.Verify_Filter_Close();  
	}                                        
       
}