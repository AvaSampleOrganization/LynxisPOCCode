package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;

import pages.Role_Management;


public class TS_RM_019 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_019";
		testDescription = "Verify whether the \"Role Added Successfully\" popup displayed after adding the Role successfully";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_019() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();
		a.Verfiy_add_new_role_navigation();  
		a.verify_pop_up_after_adding_new_role();      
	}                   

}
