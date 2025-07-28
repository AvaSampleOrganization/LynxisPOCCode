package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;

import pages.Role_Management;


public class TS_RM_027 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_027";
		testDescription = "Verify whether the description of the added Role is displayed ";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_027() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();  
		a.Verfiy_add_new_role_navigation();
		a.verify_newly_added_description_added_in_description_column();
	}          

}
