package Role_Management;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ProjectSpecificBase.WebBase;

import pages.Role_Management;


public class TS_RM_015 extends WebBase{
	@BeforeTest
	public void setValues() {
 
		testName = "TS_RM_015";
		testDescription = "Verify whether the user can close the accordian";
		category = "Test";
		testAuthor = "Uday";
	}
 
	@Test
	public void tS_RM_015() throws Exception {
		Role_Management a = new Role_Management(driver, node);
		a.login_as_local();
		a.Role_Management_Navigation();
		a.Verfiy_add_new_role_navigation();  
		a.close_accordion();
	}              

}
