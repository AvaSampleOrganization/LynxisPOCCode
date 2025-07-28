package User_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;

import pages.User_Management;

public class TS_UM_073 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_UM_073";
		testDescription = "Verify whether the Save and Apply filters are displayed under,Save Filters tab. ";
		category = "test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_UM_073() throws Exception {
		User_Management a = new User_Management(driver, node);
		a.login_as_local();
		a.verify_usermanagement_navigation();
		a.filter_navigation();
		a.verify_save_and_apply_filters_display();
	}                

}
