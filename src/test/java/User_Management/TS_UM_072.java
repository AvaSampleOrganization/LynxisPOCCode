package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.User_Management;

public class TS_UM_072 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_072";
		testDescription = "Verify whether on click of Save the filter will be saved and records will be displayed in the grid.";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_072() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		a.filter_navigation();
		a.verify_filter_save_and_records_display();
		
		
	
		
	}
  
}
