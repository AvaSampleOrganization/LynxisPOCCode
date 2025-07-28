package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;

import pages.Role_Management;


public class TS_RM_016 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_016";
		testDescription = "Verify whether the user navigated back to the Manage Role grid without saving the data by clicking the Cancel Button";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_016() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();
		a.Verfiy_add_new_role_navigation();  
		a.verify_navigated_back_to_manage_role_without_saving();
	}                         

}
