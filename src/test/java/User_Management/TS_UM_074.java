package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;

import pages.User_Management;

public class TS_UM_074 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_074";
		testDescription = "Verify whether on click of cancel the filter will close without save and apply in grid.";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_074() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		//a.filter_navigation();
		a.verify_cancel_filter_does_not_save_or_apply();  	
	}                      

}
