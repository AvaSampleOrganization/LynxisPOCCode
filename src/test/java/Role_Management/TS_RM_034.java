package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.Role_Management;


public class TS_RM_034 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_034";
		testDescription = "Verify whether the user is able to perform the functionalities in Role Field";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_034() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();  
		a.verify_clicking_edit_navigates_edit_role();
		a.verify_role_field_perform_all_functions();
	}    

}
