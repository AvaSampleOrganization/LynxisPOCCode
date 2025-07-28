package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.Role_Management;


public class TS_RM_012 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_012";
		testDescription = "Verify whether the  following details are displayed by clicking the accordian\r\n"
				+ "1.Sub Module Name 2.Functionality with Checkbox";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_012() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();
		a.Verfiy_add_new_role_navigation();  
		a.verify_user_can_select_functionalities_in_accordion();
	}             

}
