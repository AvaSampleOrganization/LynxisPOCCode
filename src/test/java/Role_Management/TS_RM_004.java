package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;

import pages.Role_Management;


public class TS_RM_004 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_004";
		testDescription = "Verify Whether the user is able to navigate to the Admin page on clicking the Admin menuin the breadcrumbs.";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_004() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();
		a.Verfiy_add_new_role_navigation();  
		a.Verify_navigate_to_admin_clicking_breadcrumbs();
	}              

}
