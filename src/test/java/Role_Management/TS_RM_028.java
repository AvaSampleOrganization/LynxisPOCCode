package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ProjectSpecificBase.WebBase;

import pages.Role_Management;


public class TS_RM_028 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_028";
		testDescription = " Verify whether by clicking the edit icon user navigates to the \"Edit Role\" page.";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_028() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();  
		a.verify_clicking_edit_navigates_edit_role();
	}            

}
