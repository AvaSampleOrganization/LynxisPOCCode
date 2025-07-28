package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;

import pages.User_Management;

public class TS_UM_083 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_083";
		testDescription = "Verify whether on  clicking the close icon, the filter pane gets closed and the applied filter gets cleared.";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_083() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		a.filter_navigation();
		a.verify_clicking_close_icon_closes_filter();
		
		   
	
		
	}

}
