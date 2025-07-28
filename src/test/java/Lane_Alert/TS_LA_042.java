package Lane_Alert;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;
import pages.Lane_Alert;

public class TS_LA_042 extends WebBase {
	@BeforeTest
	public void setValues() {

		testName = "TS_LA_042";
		testDescription = "Verify whether on hovering the verical icons the following options are displayed-\r\n"
				+ "1. Edit"
				+ "2. Delete"
				+ "3. Set as Default";
		category = "test";
		testAuthor = "Uday";
	}

	@Test
	public void tS_LA_042() throws Exception {
		Lane_Alert a = new Lane_Alert(driver, node);
		a.login_as_local();
		a.Navigate_Lane_Alert();   
		a.Filter_Navigation();
		a.Verify_Saved_Filter_UI();  
	}                          
       
}