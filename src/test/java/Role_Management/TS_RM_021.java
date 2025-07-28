package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;


import pages.Role_Management;

    
public class TS_RM_021 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_021";
		testDescription = "Verify whether the search results is displayed by clicking the search icon.";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_021() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();  
		a.verify_search_field_in_manage_role_screen();    
	}                                     

}
