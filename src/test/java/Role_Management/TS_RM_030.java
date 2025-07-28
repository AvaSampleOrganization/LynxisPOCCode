package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.Role_Management;


public class TS_RM_030 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_030";
		testDescription = "Verify Whether the user is able to navigate to the Admin page on clicking the \"Admin menu\"  in the breadcrumbs.";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_030() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();  
		a.verify_clicking_edit_navigates_edit_role();
		a.Verify_navigate_to_admin_clicking_breadcrumbs();
	}    

}
