package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;

import pages.User_Management;

public class TS_UM_076 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_076";
		testDescription = "Verify whether on clicking the clear button the Save & Apply and the Apply button will be in disabled state.";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_076() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();	
		a.verify_clear_button_filter();	
	}             

}
