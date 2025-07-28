package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;
import pages.Role_Management;


public class TS_RM_009 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_009";
		testDescription = "Verify Whether the user cannot enter the existing Role name";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_009() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();   
		a.Verfiy_add_new_role_navigation();  
		a.verify_user_cannot_enter_existing_role_name();         
	}                                                                                                           

}
