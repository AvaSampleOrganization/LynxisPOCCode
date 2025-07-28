package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.Role_Management;


public class TS_RM_011 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_011";
		testDescription = "Verify whether the accordion menu is  in \"Collapsed\" state when entering into the \"Add Role Screen\". ";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_011() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();
		a.Verfiy_add_new_role_navigation();  
		a.verify_accordion_displayed();  
	}                                     

}
