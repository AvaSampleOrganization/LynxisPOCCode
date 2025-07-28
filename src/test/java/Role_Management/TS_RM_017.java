package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;

import pages.Role_Management;


public class TS_RM_017 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_017";
		testDescription = " Verify whether the Add Button in disable mode until all the mandatory field got filled ";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_017() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();
		a.Verfiy_add_new_role_navigation();  
		a.verify_add_new_button_disabled_without_filling_mandatory_fields();
	}       
  
}
