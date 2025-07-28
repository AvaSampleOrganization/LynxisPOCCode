package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;

import pages.User_Management;

public class TS_UM_075 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_075";
		testDescription = "Verify whether on click the clear button the applied filters will be cleared.";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_075() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		a.verify_clear_filter_does_not_save_or_apply();    
	}             

}
