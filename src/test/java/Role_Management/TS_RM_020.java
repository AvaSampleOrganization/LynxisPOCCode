package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;


import pages.Role_Management;


public class TS_RM_020 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_020";
		testDescription = "Verify whether the details displayed in the Manage Role screen after adding the Role";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_020() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();
		a.Verfiy_add_new_role_navigation();  
		a.verify_the_details_displayed_after_adding_role_in_role_management();
	}                                                         

}
